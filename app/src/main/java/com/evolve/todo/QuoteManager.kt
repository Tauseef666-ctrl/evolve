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
        Quote("Your limitation—it's only your imagination.", "Unknown"),
        Quote("Push yourself, because no one else is going to do it for you.", "Unknown"),
        Quote("Great things never come from comfort zones.", "Unknown"),
        Quote("Dream it. Wish it. Do it.", "Unknown"),
        Quote("Don't stop when you're tired. Stop when you're done.", "Unknown")
    )

    fun getRandomQuote(): Quote = quotes.random()

    fun getQuoteOfTheDay(): Quote {
        val dayOfYear = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
        return quotes[dayOfYear % quotes.size]
    }
}
