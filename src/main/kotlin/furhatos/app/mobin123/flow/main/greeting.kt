package furhatos.app.mobin123.flow.main

import furhatos.app.mobin123.flow.Parent

import furhatos.nlu.common.Goodbye
import furhatos.flow.kotlin.*
import furhatos.gestures.Gestures




val Greeting: State = state(Parent) {
    onEntry {
        furhat.ask("Hello Northern illinois university")
    }

    onResponse<Goodbye> {
        furhat.say("Goodbye")
        goto(Idle)
    }

    onResponse {
        val robotResponse = call {
            getDialogCompletion()
        } as String?

        furhat.ask(robotResponse?:"Could you please repeat that")
    }

    onNoResponse {
        furhat.ask("Sorry, I didn't hear anything")
    }
    onResponse {
        furhat.say(async = true) {
            +Gestures.GazeAway
            random {
                +"Let's see"
                +"Let me think"
                +"Wait a second"
            }
        }

        val robotResponse = call {
            getDialogCompletion()
        } as String?
        furhat.ask(robotResponse?:"Could you please repeat that")
    }

}
