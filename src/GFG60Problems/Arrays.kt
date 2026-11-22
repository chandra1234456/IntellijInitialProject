package GFG60Problems

fun main() {
    secondLargest(arrayListOf(12, 35, 1, 10, 34, 1,35))
    /*secondLargest(arrayListOf(10, 5, 20, 8, 15))
    secondLargest(arrayListOf(5, 10, 15))
    secondLargest(arrayListOf(10, 10, 5))
    secondLargest(arrayListOf(5, 5, 5))
    secondLargest(arrayListOf(-5, -10, -2))*/
     moveAllZerosEnd(arrayListOf(1, 2, 0, 4, 3, 0, 5, 0))
    /*moveAllZerosEnd(arrayListOf(10, 20, 30))
    moveAllZerosEnd(arrayListOf(0, 0))*/
    reverseAnArray(arrayListOf(1, 2, 0, 4, 3, 0, 5, 0))
    reverseAnArrayNew(arrayListOf(1, 2, 0, 4, 0, 5, 0))
    /*rotateAnArray(arrayListOf(1, 2, 0,4),2)*/
    duplicatesInArray(arrayListOf(1, 2,2,5, 0, 4, 0, 5, 0))
    duplicatesInArrayNew(arrayListOf(1, 2,2,5, 0, 4, 0, 5, 0))
}
fun duplicatesInArrayNew(list: ArrayList<Int>) {
    val seen = HashSet<Int>()
    val duplicates = HashSet<Int>()
    for (num in list) {
        if (!seen.add(num)) {
            duplicates.add(num)
        }
    }
    println(duplicates.joinToString())
    println(seen.joinToString())
}
fun duplicatesInArrayNewTwo(list: ArrayList<Int>) {
    val duplicates = ArrayList<Int>()
    val seen = ArrayList<Int>()
    for (num in list) {
        if (num in seen) {
            if (num !in duplicates) {
                duplicates.add(num)
            }
        } else {
            seen.add(num)
        }
    }

    println(duplicates.joinToString())
    println(seen.joinToString())
}
fun duplicatesInArray(list: ArrayList<Int>){
    val duplicates = ArrayList<Int>()
    val seen = ArrayList<Int>()
    for(num in list){
        if (num !in duplicates){
            duplicates.add(num)
            }else{
            seen.add(num)

        }
    }
    println(duplicates.joinToString())
    println(seen.joinToString())
}
fun reverseAnArrayNew(list: ArrayList<Int>){
    var left = 0
    var right = list.size-1
    while(left <right){
        val temp = list[left]
        list[left] = list[right]
        list[right] = temp
        left++
        right--
    }
    println(list.joinToString())
}
fun reverseAnArray(list: ArrayList<Int>){
    val reversedList = ArrayList<Int>()
    for (i in list.size-1 downTo 0){
        reversedList.add(list[i])
    }
   println(reversedList.joinToString())
}
fun secondLargest(list : ArrayList<Int>){
    var firstLargest = Int.MIN_VALUE
    var secondLargest = Int.MIN_VALUE
    var thirdLargest = Int.MIN_VALUE
    for (num in list){
        if (num>firstLargest){
            secondLargest = firstLargest
            thirdLargest = secondLargest
            firstLargest = num
        }else if(num<firstLargest && num > secondLargest){
            secondLargest = num
        }else if(num<firstLargest && num > secondLargest && num > thirdLargest ){
            thirdLargest = num
        }
    }
    println(firstLargest)
    println(secondLargest)
    println(thirdLargest)
}
fun moveAllZerosEnd(list : ArrayList<Int>){
    var count = 0
    for (num in list){
        if (num != 0){
            list[count] = num
            count ++
        }
    }
    while(count<list.size){
        list[count]=0
        count++
    }
    println(list.joinToString())
}

