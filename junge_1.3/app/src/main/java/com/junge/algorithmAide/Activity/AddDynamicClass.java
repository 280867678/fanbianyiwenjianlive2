package com.junge.algorithmAide.Activity;

import a.b.c.j;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import b.c.a.a.b;
import b.c.a.a.c;
import b.c.a.a.d;
import b.c.a.d.a;
import b.c.a.g.f;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.HookData;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class AddDynamicClass extends j {
    public String p;
    public a q;
    public CheckBox r;
    public CheckBox s;
    public ArrayList<HookData> t = new ArrayList<>();
    public Toolbar u;

    @Override // a.b.c.j, a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_add_dynamic_class);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("appName");
        this.p = intent.getStringExtra("packageName");
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.u = toolbar;
        toolbar.setTitle(stringExtra + "-" + this.p);
        this.r = (CheckBox) findViewById(R.id.isConstructor);
        this.s = (CheckBox) findViewById(R.id.isIntercept);
        this.r.setOnCheckedChangeListener(new b.c.a.a.a(this));
        this.s.setOnCheckedChangeListener(new b(this));
        this.q = new a(this, (ListView) findViewById(R.id.ImageListView));
        x();
        ((Button) findViewById(R.id.addClass)).setOnClickListener(new c(this));
        a aVar = this.q;
        aVar.f2613c.setOnItemClickListener(new d(this));
    }

    public void x() {
        this.q.f2612b.clear();
        ArrayList<HookData> b2 = f.b(this.p);
        this.t = b2;
        Iterator<HookData> it = b2.iterator();
        while (it.hasNext()) {
            HookData next = it.next();
            String methodName = next.getMethodName();
            String className = next.getClassName();
            if (!methodName.equals("") && !className.equals("")) {
                a aVar = this.q;
                aVar.f2611a.add(new b.c.a.d.b((int) R.drawable.icon_dy, methodName, className, next));
                try {
                    aVar.f2612b.notifyDataSetChanged();
                } catch (Exception unused) {
                }
            }
        }
    }
}
