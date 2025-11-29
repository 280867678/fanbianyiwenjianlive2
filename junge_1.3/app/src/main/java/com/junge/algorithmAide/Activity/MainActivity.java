package com.junge.algorithmAide.Activity;

import a.b.c.i;
import a.b.c.j;
import a.b.e.a.d;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import b.c.a.a.t;
import b.c.a.a.u;
import b.c.a.a.v;
import b.c.a.a.w;
import b.c.a.a.x;
import b.c.a.b.b;
import b.c.a.c.c;
import b.c.a.c.e;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.junge.algorithmAide.MyApplication;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.AppData;
import com.junge.algorithmAide.hook.Tools;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class MainActivity extends j {
    public Handler p;

    /* loaded from: classes.dex */
    public class a extends Handler {

        /* renamed from: com.junge.algorithmAide.Activity.MainActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class DialogInterface$OnClickListenerC0059a implements DialogInterface.OnClickListener {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ AppData f2866b;

            public DialogInterface$OnClickListenerC0059a(AppData appData) {
                this.f2866b = appData;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Uri parse = Uri.parse(this.f2866b.getDownloadUrl());
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(parse);
                MainActivity.this.startActivity(intent);
                MainActivity.this.finish();
            }
        }

        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MainActivity mainActivity;
            String str;
            MyApplication.f2876c.getClass();
            AppData appData = MyApplication.f2877d;
            if (appData == null) {
                mainActivity = MainActivity.this;
                str = "检测更新失败，请重试";
            } else if (appData.getVersion() > Tools.h(MainActivity.this)) {
                i.a aVar = new i.a(MainActivity.this);
                aVar.f40a.f1574d = "发现新版本";
                String updateMsg = appData.getUpdateMsg();
                AlertController.b bVar = aVar.f40a;
                bVar.f1576f = updateMsg;
                DialogInterface$OnClickListenerC0059a aVar2 = new DialogInterface$OnClickListenerC0059a(appData);
                bVar.f1577g = "下载";
                bVar.h = aVar2;
                bVar.k = false;
                aVar.a().show();
                return;
            } else {
                mainActivity = MainActivity.this;
                str = "当前已是最新版本";
            }
            Toast.makeText(mainActivity, str, 1).show();
        }
    }

    @Override // a.b.c.j, a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(getString(R.string.title_package));
        arrayList2.add(getString(R.string.title_log));
        arrayList2.add(getString(R.string.title_about));
        arrayList.add(new e());
        arrayList.add(new c());
        arrayList.add(new b.c.a.c.a());
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewPager);
        viewPager.setAdapter(new b(arrayList, arrayList2, this.f1011g.f1013a.f1019f, this));
        viewPager.setOffscreenPageLimit(4);
        ((TabLayout) findViewById(R.id.tablayout)).setupWithViewPager(viewPager);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (!Tools.isModuleActive()) {
            toolbar.setTitle(((Object) toolbar.getTitle()) + "(Xposed模块未激活)");
            toolbar.setTitleTextColor(getResources().getColor(R.color.red));
        }
        w(toolbar);
        DrawerLayout drawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        a.b.c.c cVar = new a.b.c.c(this, drawerLayout, toolbar, R.string.text_drawer_open, R.string.text_drawer_close);
        DrawerLayout drawerLayout2 = cVar.f19b;
        View e2 = drawerLayout2.e(8388611);
        cVar.e(e2 != null ? drawerLayout2.n(e2) : false ? 1.0f : 0.0f);
        d dVar = cVar.f20c;
        DrawerLayout drawerLayout3 = cVar.f19b;
        View e3 = drawerLayout3.e(8388611);
        int i = e3 != null ? drawerLayout3.n(e3) : false ? cVar.f22e : cVar.f21d;
        if (!cVar.f23f && !cVar.f18a.d()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            cVar.f23f = true;
        }
        cVar.f18a.b(dVar, i);
        drawerLayout.getClass();
        if (drawerLayout.u == null) {
            drawerLayout.u = new ArrayList();
        }
        drawerLayout.u.add(cVar);
        View childAt = ((NavigationView) findViewById(R.id.nav_view)).h.f2251c.getChildAt(0);
        ((TextView) childAt.findViewById(R.id.about_title)).setOnClickListener(new t(this, viewPager, drawerLayout));
        this.p = new a();
        ((TextView) childAt.findViewById(R.id.update_title)).setOnClickListener(new u(this, drawerLayout));
        ((TextView) childAt.findViewById(R.id.group_title)).setOnClickListener(new v(this, drawerLayout));
        ((TextView) childAt.findViewById(R.id.agreement_title)).setOnClickListener(new w(this, drawerLayout));
        ((TextView) childAt.findViewById(R.id.web_title)).setOnClickListener(new x(this, drawerLayout));
    }
}
