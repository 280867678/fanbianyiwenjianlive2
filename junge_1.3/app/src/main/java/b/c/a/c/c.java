package b.c.a.c;

import a.b.c.i;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import androidx.fragment.app.Fragment;
import com.junge.algorithmAide.Activity.LogListViewActivity;
import com.junge.algorithmAide.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class c extends Fragment {
    public b.c.a.d.a V;
    public View W;
    public String X;
    public EditText Y;

    /* loaded from: classes.dex */
    public class a implements AdapterView.OnItemLongClickListener {

        /* renamed from: b.c.a.c.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class DialogInterface$OnClickListenerC0054a implements DialogInterface.OnClickListener {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ b.c.a.d.b f2604b;

            public DialogInterface$OnClickListenerC0054a(b.c.a.d.b bVar) {
                this.f2604b = bVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                new File(c.this.X + "algorithmAide_" + this.f2604b.f2617d.toString() + ".db").delete();
                c.this.c0("");
            }
        }

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            b.c.a.d.b bVar = (b.c.a.d.b) c.this.V.f2612b.getItem(i);
            i.a aVar = new i.a(c.this.e());
            aVar.f40a.f1574d = "提示";
            StringBuilder i2 = b.a.a.a.a.i("是否确定删除Log数据：");
            i2.append(bVar.f2617d.toString());
            String sb = i2.toString();
            AlertController.b bVar2 = aVar.f40a;
            bVar2.f1576f = sb;
            bVar2.i = "取消";
            bVar2.j = null;
            DialogInterface$OnClickListenerC0054a aVar2 = new DialogInterface$OnClickListenerC0054a(bVar);
            bVar2.f1577g = "确认删除";
            bVar2.h = aVar2;
            bVar2.k = false;
            aVar.a().show();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            b.c.a.d.b bVar = (b.c.a.d.b) c.this.V.f2612b.getItem(i);
            Intent intent = new Intent();
            intent.setClass(c.this.e(), LogListViewActivity.class);
            intent.putExtra("appName", bVar.f2614a);
            intent.putExtra("packageName", bVar.f2617d.toString());
            c.this.b0(intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.W = layoutInflater.inflate(R.layout.fragment_package, viewGroup, false);
        b.c.a.d.a aVar = new b.c.a.d.a(e(), (ListView) this.W.findViewById(R.id.ImageListView));
        this.V = aVar;
        aVar.f2613c.setOnItemClickListener(new b());
        b.c.a.d.a aVar2 = this.V;
        aVar2.f2613c.setOnItemLongClickListener(new a());
        this.X = Environment.getExternalStorageDirectory().toString();
        this.X = b.a.a.a.a.g(new StringBuilder(), this.X, "/algorithmAide/databases/");
        EditText editText = (EditText) this.W.findViewById(R.id.search);
        this.Y = editText;
        editText.addTextChangedListener(new b.c.a.c.b(this));
        d0();
        return this.W;
    }

    @Override // androidx.fragment.app.Fragment
    public void H() {
        this.D = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void a0(boolean z) {
        super.a0(z);
        if (this.W != null && z) {
            d0();
        }
    }

    public void c0(String str) {
        ArrayList arrayList;
        this.V.f2612b.clear();
        File[] listFiles = new File(this.X).listFiles();
        if (listFiles == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (File file : listFiles) {
                arrayList2.add(file.getName());
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            PackageManager packageManager = e().getPackageManager();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.startsWith("algorithmAide_") && str2.endsWith(".db")) {
                    String substring = str2.substring(str2.indexOf("_") + 1, str2.lastIndexOf(".db"));
                    try {
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(substring, 0);
                        String charSequence = applicationInfo.loadLabel(packageManager).toString();
                        if (str.equals("") || substring.contains(str) || charSequence.contains(str)) {
                            Drawable loadIcon = applicationInfo.loadIcon(packageManager);
                            b.c.a.d.a aVar = this.V;
                            aVar.f2611a.add(new b.c.a.d.b(loadIcon, charSequence, substring, substring));
                            aVar.f2612b.notifyDataSetChanged();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public void d0() {
        this.V.f2612b.clear();
        c0(this.Y.getText().toString());
    }
}
