package b.c.a.a;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import b.c.a.d.a;
import b.c.a.d.b;
import com.junge.algorithmAide.Activity.LogListViewActivity;
import com.junge.algorithmAide.Activity.LogReadActivirt;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.LogData;

/* loaded from: classes.dex */
public class q implements AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f2582b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LogListViewActivity f2583c;

    public q(LogListViewActivity logListViewActivity, String str) {
        this.f2583c = logListViewActivity;
        this.f2582b = str;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Intent intent = new Intent();
        LogReadActivirt.q = (LogData) ((b) LogListViewActivity.A.f2612b.getItem(i)).f2617d;
        intent.putExtra("appName", this.f2582b);
        intent.setClass(this.f2583c, LogReadActivirt.class);
        a aVar = LogListViewActivity.A;
        ((b) aVar.f2612b.getItem(i)).f2620g = this.f2583c.getResources().getColor(R.color.red);
        try {
            aVar.f2612b.notifyDataSetChanged();
        } catch (Exception unused) {
        }
        this.f2583c.startActivity(intent);
    }
}
