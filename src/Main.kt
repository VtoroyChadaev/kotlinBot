package bot
import java.security.MessageDigest
import java.util.Scanner

fun introduceToUser(botName: String, birthDate: String) {
    println(
    """
        Hello! My name is $botName
        I was born on $birthDate.
        My homeland is Kotlin Island, Saint Petersburg
    """.trimIndent())
}

fun greetUser(userName: String){
    println("What a great name you have, ${userName}!")
}

fun askForName(): String {
    var userName: String
    print("Please, remind me your name.\n> ")

    do {
        userName = Scanner(System.`in`).nextLine()

        if (userName.isEmpty()) {
            print("Please, provide your name:-]\n> ")
        }
    } while (userName.isEmpty())

    return userName
}

fun getAgeRemainders(): IntArray {
    var collected = 0
    val numbers = IntArray(3)
    print("Enter remainders of dividing your age by 3, 5 and 7.\n> ")
    do {
        val scanner = Scanner(System.`in`)
        if (!scanner.hasNextInt()) {
            print("Please, provide a positive whole number ;-)\n> ")
            scanner.nextLine()
            continue
        }

        val providedNumber = scanner.nextInt()

        if (providedNumber < 0) {
            println("Whoa, what a hacker I've met :-@")
            print("Please, provide a positive whole number ;-)\n> ")
            scanner.nextLine()
            continue
        }

        var flag = true
        when (collected) {
            0 -> if (providedNumber >= 3) {
                    print("Cheating is bad. Provide a remainder of dividing your age by 3\n> ")
                    flag = false
                }

            1 -> if (providedNumber >= 5) {
                    print("Cheating is bad. Provide a remainder of dividing your age by 5\n> ")
                    flag = false
                }

            2 -> if (providedNumber >= 7) {
                    print("Cheating is bad. Provide a remainder of dividing your age by 7\n> ")
                    flag = false
                }
        }

        if (!flag) {
            scanner.nextLine()
            continue
        }

        numbers[collected++] = providedNumber
        print("> ")
    } while(collected < 3)

    return numbers
}

fun calcAge(remainders357: IntArray): Int {
    /* here we have a set of three linear equations for given r3, r5, r7
        3 * y + r3 = x
        5 * z + r5 = x
        7 * w + r7 = x

    let's line them up by y, z and w
        105 * y + 35 * r3 = 35 * x
        105 * z + 21 * r5 = 21 * x
        105 * w + 15 * r7 = 15 * x
     */
    // if we multiply first by 2 and sum them up, then we get
    // 105 * (2 * y + z + w) + 70 * r3 + 21 * r5 + 15 * r7 = 106 * x
    // thus x = 70 * r3 + 21 * r5 + 15 * r7 (mod 105)
    // for any x from {0, 1, ... , 104}
    // that's just fits humans' age!!
    var flag = true
    for (r in remainders357) {
        if (r != 0) {
            flag = false
            break
        }
    }

    if (flag) { return 105 }
    return (remainders357[0] * 70 + remainders357[1] * 21 + remainders357[2] * 15) % 105
}

fun sha256(input: String): String {
    val digest = MessageDigest.getInstance("SHA-256")
    val hashBytes = digest.digest(input.toByteArray())
    return hashBytes.joinToString("") { String.format("%02x", it) }
}

fun dumbTest() {
    print("""
        Why do we use methods?
        1. To repeat a statement multiple times.
        2. To decompose a program into several small subroutines.
        3. To determine the execution time of a program.
        4. To interrupt the execution of a program.
        > 
        """.trimIndent())

    do {
        val scanner = Scanner(System.`in`)
        if (!scanner.hasNextInt()) {
            print("Please, provide a number corresponding to an answer\n> ")
            scanner.nextLine()
            continue
        }

        val providedAnswer = scanner.nextInt()
        when (providedAnswer) {
            2 -> {
                println("Congratulations, have a nice day!")
                break
            }
            in (1..4).filter {it != 2} -> print("Please, try again\n> ")
            else -> print("Please, provide a number corresponding to an answer\n> ")
        }
    } while(true)

}

fun main() {
    introduceToUser("Wizard", "20251022")

    val userName = askForName()
    greetUser(userName)

    println("Let me guess your age")

    val rems = getAgeRemainders()
    val age = calcAge(rems)

    println("Let's say your age is $age")
    dumbTest()
}
