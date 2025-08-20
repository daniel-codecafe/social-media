import Card from 'react-bootstrap/Card';
import { useQuery } from "@tanstack/react-query"

const getComments = async (postId: number) => {
    const response = await fetch(`http://localhost:8080/comments/post/${postId}`);

    if (!response.ok) {
        return
    }

    return response.json();
}

function CommentList({ postId }: { postId: number }) {
    const { data, isPending, isError } = useQuery({
        queryFn: () => getComments(postId),
        queryKey: ["comments", postId]
    })

    if (isPending) { return; }
    if (isError) { return; }

    return data.map((comment: any, index: number) => {
        return (
            <Card key={index} style={{ width: '16rem' }}>
                <Card.Body>
                    <Card.Text>{comment.contents}</Card.Text>
                </Card.Body>
            </Card>
        )
    });
}

export default CommentList
