import { useMutation, useQueryClient } from '@tanstack/react-query'
import PostList from "./PostList"

const makePost = async (formData: FormData) => {
    const response = await fetch("http://localhost:8080/posts", {
        method: "POST",
        body: {
            title: formData.get("title"),
            contents: formData.get("contents")
        } as any
    });
    if (!response.ok) {
        throw new Error('Failed to create post');
    }
    return response.json();
}

function App() {
    const queryClient = useQueryClient();

    const mutation = useMutation({
        mutationFn: makePost,
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ['posts'] });
        },
    });

    const handleSubmit = (formData: FormData) => {
        mutation.mutate(formData);
    };

    return <>
        <PostList />
        <form action={handleSubmit}>
            <div>
                <label htmlFor="title">Title</label>
                <input type="text" name="title" />
            </div>
            <div>
                <label htmlFor="contents">Content</label>
                <textarea name="contents" />
            </div>
            <input type="submit" value="Submit" disabled={mutation.isPending} />
        </form>
    </>
}

export default App
