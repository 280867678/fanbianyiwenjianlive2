package com.junge.algorithmAide.Activity;

import a.b.c.i;
import a.b.c.j;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.Toolbar;
import b.c.a.a.q;
import b.c.a.a.r;
import b.c.a.a.s;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.CipherData;
import com.junge.algorithmAide.bean.LogData;
import com.junge.algorithmAide.db.CipherDataDao;
import com.junge.algorithmAide.db.DynamicClassDataDao;
import com.junge.algorithmAide.db.MessageDigestDataDao;
import com.junge.algorithmAide.hook.Tools;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class LogListViewActivity extends j {
    public static b.c.a.d.a A;
    public Toolbar p;
    public String q;
    public DynamicClassDataDao r;
    public MessageDigestDataDao s;
    public CipherDataDao t;
    public EditText v;
    public ProgressDialog z;
    public ArrayList<LogData> u = new ArrayList<>();
    public HashMap<Integer, String> w = new HashMap<>();
    public String x = "";
    public b y = new b();

    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            LogListViewActivity.this.r.deleteAll();
            LogListViewActivity.this.s.deleteAll();
            LogListViewActivity.this.t.deleteAll();
            LogListViewActivity.A.f2612b.clear();
        }
    }

    /* loaded from: classes.dex */
    public class b extends Handler {
        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                LogListViewActivity.this.z.cancel();
                LogListViewActivity.this.y("");
                return;
            }
            LogListViewActivity.this.u.clear();
        }
    }

    @Override // a.b.c.j, a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_log_list_view);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("appName");
        this.q = intent.getStringExtra("packageName");
        this.p = (Toolbar) findViewById(R.id.toolbar);
        b.c.a.d.a aVar = new b.c.a.d.a(this, (ListView) findViewById(R.id.ImageListView));
        A = aVar;
        aVar.f2613c.setOnItemClickListener(new q(this, stringExtra));
        String str = stringExtra + " - 日志列表";
        this.x = str;
        this.p.setTitle(str);
        w(this.p);
        EditText editText = (EditText) findViewById(R.id.search);
        this.v = editText;
        editText.addTextChangedListener(new r(this));
        this.u.clear();
        this.w.clear();
        this.z = ProgressDialog.show(this, "", "正在加载日志数据...");
        new s(this).start();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.log_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.clear) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (A.f2612b.getCount() <= 0) {
            return true;
        }
        i.a aVar = new i.a(this);
        AlertController.b bVar = aVar.f40a;
        bVar.f1574d = "提示";
        bVar.f1576f = "是否确定清空所有数据";
        a aVar2 = new a();
        bVar.f1577g = "确认删除";
        bVar.h = aVar2;
        bVar.i = "取消";
        bVar.j = null;
        bVar.k = false;
        aVar.a().show();
        return true;
    }

    public void x(ArrayList<LogData> arrayList) {
        try {
            for (CipherData cipherData : this.t.queryBuilder().a()) {
                String methodName = cipherData.getMethodName();
                if (methodName != null) {
                    int i = 2;
                    if (!methodName.contains("AES")) {
                        if (methodName.contains("DES")) {
                            i = 3;
                        } else if (methodName.contains("RSA")) {
                            i = 4;
                        }
                    }
                    arrayList.add(new LogData(i, cipherData));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void y(String str) {
        String str2;
        A.f2612b.clear();
        String lowerCase = str.toLowerCase();
        Iterator<LogData> it = this.u.iterator();
        while (it.hasNext()) {
            LogData next = it.next();
            int hashCode = next.hashCode();
            if (this.w.containsKey(Integer.valueOf(hashCode))) {
                str2 = this.w.get(Integer.valueOf(hashCode));
            } else {
                String obj = next.getData().toString();
                this.w.put(Integer.valueOf(hashCode), obj);
                str2 = obj;
            }
            if (lowerCase.equals("") || str2 == null || str2.contains(lowerCase)) {
                String methodName = next.getMethodName();
                String i = Tools.i(next.getTime(), new String[0]);
                int type = next.getType();
                int i2 = R.drawable.icon_dy;
                if (type != 0) {
                    if (type == 1) {
                        i2 = R.drawable.icon_digest;
                    } else if (type == 2) {
                        i2 = R.drawable.icon_aes;
                    } else if (type == 3) {
                        i2 = R.drawable.icon_des;
                    } else if (type == 4) {
                        i2 = R.drawable.icon_rsa;
                    }
                }
                b.c.a.d.a aVar = A;
                aVar.f2611a.add(new b.c.a.d.b(i2, methodName, i, next));
                try {
                    aVar.f2612b.notifyDataSetChanged();
                } catch (Exception unused) {
                }
            }
        }
        Toolbar toolbar = this.p;
        toolbar.setTitle(this.x + " - " + A.f2612b.getCount() + "条数据");
    }
}
