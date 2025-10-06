package orlando.leyva.mydigimind.ui.dashboard

import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import orlando.leyva.mydigimind.R
import orlando.leyva.mydigimind.databinding.FragmentDashboardBinding
import orlando.leyva.mydigimind.ui.Task
import orlando.leyva.mydigimind.ui.home.HomeFragment
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class DashboardFragment : Fragment() {

    private lateinit var dashboardViewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        dashboardViewModel =
            ViewModelProvider(this).get(DashboardViewModel::class.java)

        val root = inflater.inflate(R.layout.fragment_dashboard, container, false)

        val btn_save: Button = root.findViewById(R.id.btn_save)
        val et_title: EditText = root.findViewById(R.id.et_task)
        val checkMonday: CheckBox = root.findViewById(R.id.checkMonday)
        val checkTuesday: CheckBox = root.findViewById(R.id.checkTuesday)
        val checkWednesday: CheckBox = root.findViewById(R.id.checkWednesday)
        val checkThursday: CheckBox = root.findViewById(R.id.checkThursday)
        val checkFriday: CheckBox = root.findViewById(R.id.checkFriday)
        val checkSaturday: CheckBox = root.findViewById(R.id.checkSaturday)
        val checkSunday: CheckBox = root.findViewById(R.id.checkSunday)
        val btn_time: Button = root.findViewById(R.id.btn_time)

        btn_time.setOnClickListener {
            val cal = Calendar.getInstance()
            val timeSetListener = TimePickerDialog.OnTimeSetListener { timePicker, hour, minute ->
                cal.set(Calendar.HOUR_OF_DAY, hour)
                cal.set(Calendar.MINUTE, minute)

                btn_time.text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(cal.time)
            }
            TimePickerDialog(
                root.context,
                timeSetListener,
                cal.get(Calendar.HOUR_OF_DAY),
                cal.get(Calendar.MINUTE),
                true
            ).show()
        }

        btn_save.setOnClickListener {
            val title = et_title.text.toString()
            val time = btn_time.text.toString()
            val days = ArrayList<String>()

            if (checkMonday.isChecked) days.add("Monday")
            if (checkTuesday.isChecked) days.add("Tuesday")
            if (checkWednesday.isChecked) days.add("Wednesday")
            if (checkThursday.isChecked) days.add("Thursday")
            if (checkFriday.isChecked) days.add("Friday")
            if (checkSaturday.isChecked) days.add("Saturday")
            if (checkSunday.isChecked) days.add("Sunday")

            val task = Task(title, days, time)
            HomeFragment.tasks.add(task)
            Toast.makeText(root.context, "New task added", Toast.LENGTH_LONG).show()
        }

        dashboardViewModel.text.observe(viewLifecycleOwner, Observer {
        })

        return root
    }
}