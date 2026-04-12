package classes.interfaces

import Post
import classes.Comment

interface IWallService {
    fun add(post: Post): Post

    fun update(post: Post): Boolean

    fun clear()

    fun createComment(postId: Int, comment: Comment): Comment
}