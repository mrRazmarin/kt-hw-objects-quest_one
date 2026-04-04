import classes.Comments
import classes.Copyright
import classes.Likes
import classes.View
import org.junit.After

import org.junit.Test
import kotlin.test.assertEquals


class WallServiceTest {

    @Test
    fun addTest() {
        val postOne = WallService.add(
            Post(
                id = 11,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(
                    count = 3,
                    canPost = true,
                    groupsCanPost = false,
                    canClose = true,
                    canOpen = false
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 1000
                )
            )
        )

        val postTwo = WallService.add(
            Post(
                id = 15,
                ownerId = 2,
                createdBy = 2,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 2,
                comments = Comments(
                    count = 4,
                    canPost = false,
                    groupsCanPost = true,
                    canClose = false,
                    canOpen = true
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 10000
                )
            )
        )

        assertEquals(expected = 1, actual = postOne.id)
        assertEquals(expected = 2, actual = postTwo.id)
    }

    @Test
    fun updateExistsTest() {
        val postAdded = WallService.add(
            Post(
                id = 11,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(
                    count = 3,
                    canPost = true,
                    groupsCanPost = false,
                    canClose = true,
                    canOpen = false
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 1000
                )
            )
        )

        val updateEntity = Post(
            id = postAdded.id,
            ownerId = 1,
            createdBy = 1,
            date = 2026_01_01,
            text = "Hello world",
            replyOwnerId = 1,
            comments = Comments(
                count = 2,
                canPost = true,
                groupsCanPost = false,
                canClose = true,
                canOpen = false
            ),
            copyright = Copyright(
                id = 2,
                link = "link_test",
                name = "Name_test",
                type = "Type_test"
            ),
            likes = Likes(
                count = 2,
                userLikes = true,
                canLikes = false,
                canPublish = true
            ),
            views = View(
                count = 100_000
            )
        )

        val updateResult = WallService.update(updateEntity)

        assertEquals(expected = true, actual = updateResult)
    }

    @Test
    fun updateNotExistsTest() {
        val postAdded = WallService.add(
            Post(
                id = 11,
                ownerId = 1,
                createdBy = 1,
                date = 2026_01_01,
                text = "Hello",
                replyOwnerId = 1,
                comments = Comments(
                    count = 3,
                    canPost = true,
                    groupsCanPost = false,
                    canClose = true,
                    canOpen = false
                ),
                copyright = Copyright(
                    id = 1,
                    link = "link_test",
                    name = "Name_test",
                    type = "Type_test"
                ),
                likes = Likes(
                    count = 4,
                    userLikes = true,
                    canLikes = false,
                    canPublish = true
                ),
                views = View(
                    count = 1000
                )
            )
        )

        val updateEntity = Post(
            id = 33,
            ownerId = 1,
            createdBy = 1,
            date = 2026_01_01,
            text = "Hello world",
            replyOwnerId = 1,
            comments = Comments(
                count = 2,
                canPost = true,
                groupsCanPost = false,
                canClose = true,
                canOpen = false
            ),
            copyright = Copyright(
                id = 2,
                link = "link_test",
                name = "Name_test",
                type = "Type_test"
            ),
            likes = Likes(
                count = 2,
                userLikes = true,
                canLikes = false,
                canPublish = true
            ),
            views = View(
                count = 100_000
            )
        )

        val updateResult = WallService.update(updateEntity)

        assertEquals(expected = false, actual = updateResult)
    }

    @After
    fun clearDataAfterEachTest() {
        WallService.clear()
    }
}