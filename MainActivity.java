package com.example.practical;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText e1;
    Button b1;
    TextView t1;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1=findViewById(R.id.e1);
        b1=findViewById(R.id.b1);
        t1=findViewById(R.id.t1);

        b1.setOnCreateContextMenuListener(this);
    }

    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo){
        super.onCreateContextMenu(menu,v,menuInfo);
        menu.add(1,1,1,"Find Factorial");
        menu.add(2,2,2,"Sum of digit");
    }

    public boolean onContextItemSelected(MenuItem item)
    {
        int n = Integer.parseInt(e1.getText().toString());

        switch (item.getItemId()){

            case 1:
                int fact=1;
                for(int i=1; i<=n;i++){
                    fact=fact*i;
                }
                t1.setText("Factorial of "+n+"is: "+fact);

                break;

            case 2:
                int sum=0,rem=0;

                while(n>0){
                    rem=n%10;
                    sum=sum+rem;
                    n=n/10;
                }
                t1.setText("Sum of Digits is: "+sum);

        }
        return true;
    }
}