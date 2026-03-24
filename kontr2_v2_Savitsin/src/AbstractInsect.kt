import kotlinx.coroutines.*
import  InsectInterface.*
abstract class AbstractInsect : InsectInterface
{
    abstract override fun displayInfo()
    abstract override fun SpeedInsect()
}