package furhatos.app.mobin123

import furhatos.app.mobin123.flow.Init
import furhatos.flow.kotlin.Flow
import furhatos.skills.Skill

class Mobin123Skill : Skill() {
    override fun start() {
        Flow().run(Init)
    }
}

fun main(args: Array<String>) {
    Skill.main(args)
}
