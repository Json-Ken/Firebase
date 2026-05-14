package com.example.firebase

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class MainActivity : AppCompatActivity() {
    lateinit var EdtEmail:EditText
    lateinit var EdtPass:EditText
    lateinit var EdtConfirmpass:EditText
    lateinit var Btnsignup:Button
    lateinit var TvDirectLOgin:TextView
    lateinit var auth:FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        EdtEmail=findViewById(R.id.etSEmailAddress)
        EdtPass=findViewById(R.id.etSPassword)
        EdtConfirmpass=findViewById(R.id.etSConfPassword)
        Btnsignup=findViewById(R.id.btnSSigned)
        TvDirectLOgin=findViewById(R.id.tvRedirectLogin)
        auth=Firebase.auth

        TvDirectLOgin.setOnClickListener {
            val intent=Intent(this,login::class.java)
            startActivity(intent)
        }
        Btnsignup.setOnClickListener {
            SignUpUser()
        }
    }
    private fun SignUpUser(){
        val email = EdtEmail.text.toString()
        val pass=EdtPass.text.toString()
        val confirmpass=EdtConfirmpass.text.toString()
        if (email.isBlank()||pass.isBlank()||confirmpass.isBlank()){
            Toast.makeText(this,"Please email and password can not be blank",Toast.LENGTH_LONG).show()
            return
        }else if (pass!=confirmpass){
            Toast.makeText(this,"Password do not match",Toast.LENGTH_LONG).show()
        }
        auth.createUserWithEmailAndPassword(email,pass).addOnCompleteListener(this){
            if (it.isSuccessful){
                Toast.makeText(this,"Signed Successfully",Toast.LENGTH_LONG).show()
            }else Toast.makeText(this,"Failed to create",Toast.LENGTH_LONG).show()
        }
    }
}