import classes.Comment
import classes.exception.PostNotFoundException
import classes.interfaces.IWallService

object WallService: IWallService {
    private var posts = emptyArray<Post>()

    private var comments = emptyArray<Comment>()

    private var nextId = 1

    override fun clear() {
        posts = emptyArray()
        comments = emptyArray()
        nextId = 1
    }

    override fun add(post: Post): Post {
        post.id = nextId++
        posts += post

        return posts.last()
    }

    override fun update(post: Post): Boolean {
        var tempBool = false

        for((index, item) in posts.withIndex()) {
            if(post.id == item.id){
                posts[index] = post
                tempBool = true
                break
            }
        }
        return tempBool
    }

    override fun createComment(postId: Int, comment: Comment): Comment {
        if (posts.none {it.id == postId}){
            throw PostNotFoundException(message = "Post not found with id = $postId")
        }
        comments += comment
        return comment
    }
}