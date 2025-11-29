package b.c.a.c;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import b.c.a.g.f;
import com.junge.algorithmAide.Activity.AppSettingActivity;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.AppInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class e extends Fragment {
    public b.c.a.d.a V;
    public View W;
    public EditText Y;
    public ProgressDialog a0;
    public ArrayList<AppInfo> X = new ArrayList<>();
    public c Z = new c();

    /* loaded from: classes.dex */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            e eVar = e.this;
            eVar.getClass();
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            PackageManager packageManager = eVar.e().getPackageManager();
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            if (queryIntentActivities != null && queryIntentActivities.size() > 0) {
                for (int i = 0; i < queryIntentActivities.size(); i++) {
                    ResolveInfo resolveInfo = queryIntentActivities.get(i);
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    eVar.X.add(new AppInfo(activityInfo.packageName, activityInfo.loadLabel(packageManager).toString(), resolveInfo.activityInfo.loadIcon(packageManager)));
                }
            }
            e.this.Z.sendMessage(Message.obtain());
        }
    }

    /* loaded from: classes.dex */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            b.c.a.d.b bVar = (b.c.a.d.b) e.this.V.f2612b.getItem(i);
            Intent intent = new Intent();
            intent.setClass(e.this.e(), AppSettingActivity.class);
            intent.putExtra("appName", bVar.f2614a);
            intent.putExtra("packageName", bVar.f2617d.toString());
            e.this.b0(intent);
        }
    }

    /* loaded from: classes.dex */
    public class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e.this.a0.cancel();
            e.this.c0("");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.W = layoutInflater.inflate(R.layout.fragment_package, viewGroup, false);
        b.c.a.d.a aVar = new b.c.a.d.a(e(), (ListView) this.W.findViewById(R.id.ImageListView));
        this.V = aVar;
        aVar.f2613c.setOnItemClickListener(new b());
        EditText editText = (EditText) this.W.findViewById(R.id.search);
        this.Y = editText;
        editText.addTextChangedListener(new d(this));
        d0();
        return this.W;
    }

    @Override // androidx.fragment.app.Fragment
    public void a0(boolean z) {
        super.a0(z);
        if (this.W != null && z) {
            d0();
        }
    }

    public void c0(String str) {
        for (int i = 0; i < this.X.size(); i++) {
            AppInfo appInfo = this.X.get(i);
            if (str.equals("") || appInfo.toString().contains(str)) {
                String packageName = appInfo.getPackageName();
                String appName = appInfo.getAppName();
                Drawable icon = appInfo.getIcon();
                if (f.a("config", packageName, false)) {
                    b.c.a.d.a aVar = this.V;
                    aVar.f2611a.add(0, new b.c.a.d.b(icon, appName, packageName, packageName));
                    try {
                        aVar.f2612b.notifyDataSetChanged();
                    } catch (Exception unused) {
                    }
                    b.c.a.d.a aVar2 = this.V;
                    ((b.c.a.d.b) aVar2.f2612b.getItem(0)).f2620g = -65536;
                    try {
                        aVar2.f2612b.notifyDataSetChanged();
                    } catch (Exception unused2) {
                    }
                } else {
                    b.c.a.d.a aVar3 = this.V;
                    aVar3.f2611a.add(new b.c.a.d.b(icon, appName, packageName, packageName));
                    aVar3.f2612b.notifyDataSetChanged();
                }
            }
        }
    }

    public void d0() {
        this.V.f2612b.clear();
        ArrayList<AppInfo> arrayList = this.X;
        if (arrayList == null || arrayList.size() == 0) {
            this.a0 = ProgressDialog.show(e(), "", "正在加载应用列表...");
            new a().start();
            return;
        }
        c0(this.Y.getText().toString());
    }
}
