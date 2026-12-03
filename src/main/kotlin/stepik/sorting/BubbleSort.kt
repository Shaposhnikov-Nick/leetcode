package stepik.sorting

/**
 * Сортировка пузырьком
 */
fun main() {
    val n = readln().toInt()
    val nums = readln().split(" ").map { it.toInt() }.toTypedArray()

    for (i in 0 until n) {
        for (j in 0 until n - i - 1) {
            if (nums[j] > nums[j + 1]) {
                val temp = nums[j]
                nums[j] = nums[j + 1]
                nums[j + 1] = temp
            }
        }
    }

    println(nums.joinToString(separator = " "))
}