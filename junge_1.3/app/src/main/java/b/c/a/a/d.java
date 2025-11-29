package b.c.a.a;

import a.b.c.i;
import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;
import b.c.a.d.b;
import b.c.a.g.f;
import com.junge.algorithmAide.Activity.AddDynamicClass;

/* loaded from: classes.dex */
public class d implements AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AddDynamicClass f2568b;

    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f2569b;

        public a(int i) {
            this.f2569b = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AddDynamicClass addDynamicClass = d.this.f2568b;
            addDynamicClass.t.remove(this.f2569b);
            f.c(addDynamicClass.p, addDynamicClass.t);
            addDynamicClass.x();
        }
    }

    public d(AddDynamicClass addDynamicClass) {
        this.f2568b = addDynamicClass;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        b bVar = (b) this.f2568b.q.f2612b.getItem(i);
        i.a aVar = new i.a(this.f2568b);
        aVar.f40a.f1574d = "提示";
        String e2 = b.a.a.a.a.e("是否确定删除自定义方法：", bVar.f2615b + " -> " + bVar.f2614a);
        AlertController.b bVar2 = aVar.f40a;
        bVar2.f1576f = e2;
        bVar2.i = "取消";
        bVar2.j = null;
        a aVar2 = new a(i);
        bVar2.f1577g = "确认删除";
        bVar2.h = aVar2;
        bVar2.k = false;
        aVar.a().show();
    }
}
