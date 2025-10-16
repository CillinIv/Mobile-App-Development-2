package org.wit.placemark.console.main

import mu.KotlinLogging
import org.wit.placemark.console.controllers.PlacemarkController
import org.wit.placemark.console.models.PlacemarkJSONStore
import org.wit.placemark.console.models.PlacemarkModel
import org.wit.placemark.console.views.PlacemarkView

private val logger = KotlinLogging.logger {}

var placemarks = PlacemarkJSONStore()
var placemarkView = PlacemarkView()
val controller = PlacemarkController()


fun main(args: Array<String>) {
    logger.info { "Launching Placemark Console App" }
    println("Placemark Kotlin App Version 1.0")

    var input: Int

    do {1
        input = controller.menu()
        when(input) {
            1 -> controller.add()
            2 -> controller.update()
            3 -> controller.list()
            4 -> controller.search()
            5 -> controller.delete()
            -99 -> controller.dummyData()
            -1 -> println("Exiting App")
            else -> println("Invalid Option")
        }
        println()
    } while (input != -1)
    logger.info { "Shutting Down Placemark Console App" }
}

