package com.evolve.todo

class QuoteManager {

    data class Quote(
        val text: String,
        val author: String
    )

    private val quotes = listOf(
        Quote("The secret of getting ahead is getting started.", "Mark Twain"),
        Quote("It is during our darkest moments that we must focus to see the light.", "Aristotle"),
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"),
        Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
        Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        Quote("It does not matter how slowly you go as long as you do not stop.", "Confucius"),
        Quote("Everything you've ever wanted is on the other side of fear.", "George Addair"),
        Quote("Hardships often prepare ordinary people for an extraordinary destiny.", "C.S. Lewis"),
        Quote("The best time to plant a tree was 20 years ago. The second best time is now.", "Chinese Proverb"),
        Quote("Your limitation — it's only your imagination.", "Unknown"),
        Quote("Push yourself, because no one else is going to do it for you.", "Unknown"),
        Quote("Great things never come from comfort zones.", "Unknown"),
        Quote("Dream it. Wish it. Do it.", "Unknown"),
        Quote("Don't stop when you're tired. Stop when you're done.", "Unknown"),
        Quote("The only impossible journey is the one you never begin.", "Tony Robbins"),
        Quote("What you get by achieving your goals is not as important as what you become by achieving your goals.", "Zig Ziglar"),
        Quote("You don't have to be great to start, but you have to start to be great.", "Zig Ziglar"),
        Quote("The mind is everything. What you think you become.", "Buddha"),
        Quote("Strive not to be a success, but rather to be of value.", "Albert Einstein"),
        Quote("The best time to act is now.", "Unknown"),
        Quote("Small daily improvements over time lead to stunning results.", "Robin Sharma"),
        Quote("Discipline is the bridge between goals and accomplishment.", "Jim Rohn"),
        Quote("Action is the foundational key to all success.", "Pablo Picasso"),
        Quote("A year from now you will wish you had started today.", "Karen Lamb"),
        Quote("What we think, we become.", "Buddha"),
        Quote("Either you run the day, or the day runs you.", "Jim Rohn"),
        Quote("Don't count the days, make the days count.", "Muhammad Ali"),
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("In the middle of difficulty lies opportunity.", "Albert Einstein"),
        Quote("Start where you are. Use what you have. Do what you can.", "Arthur Ashe"),
        Quote("Progress, not perfection.", "Unknown"),
        Quote("Every day is a chance to be better than yesterday.", "Unknown"),
        Quote("Growth begins at the end of your comfort zone.", "Unknown"),
        Quote("You are one decision away from a completely different life.", "Unknown")
    )

    fun getRandomQuote(): Quote = quotes.random()

    fun getQuoteOfTheDay(): Quote {
        val dayOfYear = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
        return quotes[dayOfYear % quotes.size]
    }
}
