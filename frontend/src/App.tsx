import { useMutation, useQueryClient } from '@tanstack/react-query'
import PostList from "./PostList"
import React, { useState } from 'react';

const makePost = async (formData: FormData) => {
    const response = await fetch("http://localhost:8080/posts", {
        method: "POST",
        body: {
            title: formData.title,
            contents: formData.contents,
        } as any
    });
    if (!response.ok) {
        throw new Error('Failed to create post');
    }
    return response.json();
}


interface FormData {
    title: string,
    contents: string,
};

function App() {
    const queryClient = useQueryClient();

    const [formState, setFormState] = useState<FormData>({title: "", contents: "String"});

    const handleChange = (event: React.FormEvent) => {
        const {name, value} = event.target;
        setFormState((prevState) => ({...prevState, [name]: value}));
    };

    const handleSubmit = (event: React.FormEvent) => {
        event.preventDefault();
        mutation.mutate(formState);
    };

    const mutation = useMutation({
        mutationFn: makePost,
        onSuccess: () => {
            queryClient.invalidateQueries({ queryKey: ['posts'] });
        },
    });

    return <>
        <PostList />
        <form onSubmit={handleSubmit} >
            <div>
                <label htmlFor="title">Title</label>
                <input type="text" name="title" onChange={handleChange} value={formState.title} />
            </div>
            <div>
                <label htmlFor="contents">Content</label>
                <textarea name="contents" onChange={handleChange} value={formState.contents} />
            </div>
            <input type="submit" value="Submit" disabled={mutation.isPending} />
        </form>
    </>
}

export default App
