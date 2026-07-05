package triwahyuningsih.polbeng.ac.id.menuexample

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import triwahyuningsih.polbeng.ac.id.menuexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.myToolbar)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(R.menu.main_menu, menu)

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId){

            R.id.menuFile -> showMessage("File Menu")

            R.id.menuEdit -> showMessage("Edit Menu")

            R.id.menuHelp -> showMessage("Help Menu")

            R.id.menuExit -> showMessage("Exit")
        }

        return true
    }

    private fun showMessage(msg:String){

        Snackbar.make(
            binding.rootLayout,
            msg,
            Snackbar.LENGTH_LONG
        ).show()

    }
}