package com.quicksoft.aispltask

import android.app.DatePickerDialog
import android.app.Dialog
import android.os.Bundle
import android.view.WindowManager
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout
import com.quicksoft.aispltask.db.MemberDbHelper
import java.util.Calendar

class AddMemberDetails : AppCompatActivity() {
    private lateinit var entermobileno: AppCompatEditText
    private lateinit var membername: AppCompatEditText
    private lateinit var subscriptionfeelabel: AppCompatEditText
    private lateinit var depositamount: AppCompatEditText
    private lateinit var loanamount: AppCompatEditText
    private lateinit var dob: AppCompatEditText
    private lateinit var joiningdate: AppCompatEditText
    private lateinit var marragedate: AppCompatEditText
    private lateinit var caste: TextInputLayout
    private lateinit var religion: TextInputLayout
    private lateinit var category: TextInputLayout
    private lateinit var aadharno: TextInputLayout
    private lateinit var secratory: RadioButton
    private lateinit var member: RadioButton

    private lateinit var male: RadioButton
    private lateinit var female: RadioButton
    private lateinit var other: RadioButton

    private lateinit var married: RadioButton
    private lateinit var umnarried: RadioButton
    private lateinit var submit: AppCompatButton
    private lateinit var backbtn: AppCompatImageView
    private lateinit var dialog: Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        AppCompatDelegate.setDefaultNightMode(
            AppCompatDelegate.MODE_NIGHT_NO
        )
        setContentView(R.layout.activity_add_member_details)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        bindViews()
        setupDobPicker()
        setupDojoingPicker()
        setupDomarragePicker()

        backbtn.setOnClickListener {
            finish()
        }

        submit.setOnClickListener {

            val role = when {
                secratory.isChecked -> "Secretary"
                member.isChecked -> "Member"
                else -> ""
            }

            val gender = when {
                male.isChecked -> "Male"
                female.isChecked -> "Female"
                other.isChecked -> "Other"
                else -> ""
            }

            val maritalStatus = when {
                married.isChecked -> "Married"
                umnarried.isChecked -> "Unmarried"
                else -> ""
            }

            val memberData = model(
                mobile = entermobileno.text.toString().trim(),
                name = membername.text.toString().trim(),
                role = role,
                subscriptionFee = subscriptionfeelabel.text.toString().trim(),
                depositAmount = depositamount.text.toString().trim(),
                loanAmount = loanamount.text.toString().trim(),
                gender = gender,
                dob = dob.text.toString().trim(),
                joiningDate = joiningdate.text.toString().trim(),
                maritalStatus = maritalStatus,
                marriageDate = marragedate.text.toString().trim(),
                caste = caste.editText?.text.toString().trim(),
                religion = religion.editText?.text.toString().trim(),
                category = category.editText?.text.toString().trim(),
                aadhar = aadharno.editText?.text.toString().trim()
            )

            val db = MemberDbHelper(this)
            db.insertMember(memberData)
            showsuccessdilaogue()
            val Handler = android.os.Handler()
            Handler.postDelayed({
               dialog.dismiss()

            }, 1500)
        }
    }
    private fun showsuccessdilaogue() {
        // Clear all fields first
        entermobileno.text?.clear()
        membername.text?.clear()
        subscriptionfeelabel.text?.clear()
        depositamount.text?.clear()
        loanamount.text?.clear()
        dob.text?.clear()
        joiningdate.text?.clear()
        marragedate.text?.clear()
        caste.editText?.text?.clear()
        religion.editText?.text?.clear()
        category.editText?.text?.clear()
        aadharno.editText?.text?.clear()

        // Reset RadioButtons
        secratory.isChecked = false
        member.isChecked = false
        male.isChecked = false
        female.isChecked = false
        other.isChecked = false
        married.isChecked = false
        umnarried.isChecked = false

        // Show success dialog
        dialog = Dialog(this)
        dialog.setContentView(R.layout.success)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT
        )
        dialog.setCancelable(true)
        dialog.setCanceledOnTouchOutside(true)
        dialog.show()
    }


    private fun bindViews() {
        backbtn = findViewById(R.id.backbtn)
        entermobileno = findViewById(R.id.entermobileno)
        membername = findViewById(R.id.membername)
        subscriptionfeelabel = findViewById(R.id.subscriptionfeelabel)
        depositamount = findViewById(R.id.depositamount)
        loanamount = findViewById(R.id.loanamount)
        dob = findViewById(R.id.dob)
        joiningdate = findViewById(R.id.joiningdate)
        marragedate = findViewById(R.id.marragedate)
        caste = findViewById(R.id.caste)
        religion = findViewById(R.id.religion)
        category = findViewById(R.id.category)
        aadharno = findViewById(R.id.adharno)

        secratory = findViewById(R.id.secratory)
        member = findViewById(R.id.member)

        male = findViewById(R.id.male)
        female = findViewById(R.id.female)
        other = findViewById(R.id.other)

        married = findViewById(R.id.married)
        umnarried = findViewById(R.id.umnarried)

        submit = findViewById(R.id.submit)
    }
    private fun setupDobPicker() {
        dob.isFocusable = false
        dob.isClickable = true

        dob.setOnClickListener {

            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate =
                        String.format(
                            "%02d-%02d-%04d",
                            selectedDay,
                            selectedMonth + 1,
                            selectedYear
                        )

                    dob.setText(formattedDate)
                },
                year,
                month,
                day
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
        }
    }
    private fun setupDojoingPicker() {
        joiningdate.isFocusable = false
        joiningdate.isClickable = true

        joiningdate.setOnClickListener {

            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate =
                        String.format(
                            "%02d-%02d-%04d",
                            selectedDay,
                            selectedMonth + 1,
                            selectedYear
                        )

                    joiningdate.setText(formattedDate)
                },
                year,
                month,
                day
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
        }
    }
    private fun setupDomarragePicker() {
        marragedate.isFocusable = false
        marragedate.isClickable = true

        marragedate.setOnClickListener {

            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate =
                        String.format(
                            "%02d-%02d-%04d",
                            selectedDay,
                            selectedMonth + 1,
                            selectedYear
                        )

                    marragedate.setText(formattedDate)
                },
                year,
                month,
                day
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
        }
    }

}
