import Card from 'react-bootstrap/Card';
import { useQuery } from "@tanstack/react-query"
import CommentList from './CommentList';

const getPosts = async () => {
    const response = await fetch("http://localhost:8080/posts");

    if (!response.ok) {
        return
    }

    return response.json();
}

function PostList() {
    const { data, isPending, isError } = useQuery({
        queryFn: getPosts,
        queryKey: ["posts"]
    })

    if (isPending) { return; }
    if (isError) { return; }

    return data.map((post: any, index: number) => {
        return (
            <PostCard post={post} key={index}/>

        )
    });
}

function PostCard(props) {
    
    return (
            <Card key={index} style={{ width: '18rem' }}>
                <Card.Body>
                    <Card.Title>{post.title}</Card.Title>
                    <Card.Text>{post.contents} {post.id}</Card.Text>
                    <CommentList postId={post.id} />
                </Card.Body>
            </Card>
    )
}

export default PostList
