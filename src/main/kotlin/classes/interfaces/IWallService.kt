package classes.interfaces

import Post

interface IWallService {
    fun add(post: Post): Post

    fun update(post: Post): Boolean

    fun clear()
}