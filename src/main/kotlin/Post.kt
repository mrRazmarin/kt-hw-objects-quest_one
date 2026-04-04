import classes.Comments
import classes.Copyright
import classes.Likes
import classes.View

data class Post(
    val id: Int,
    val ownerId: Int,
    val createdBy: Int,
    val date: Int,
    val text: String,
    val replyOwnerId: Int,
    val comments: Comments,
    val copyright: Copyright,
    val likes: Likes,
    val views: View
)