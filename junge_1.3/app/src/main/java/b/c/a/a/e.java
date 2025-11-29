package b.c.a.a;

import android.content.Intent;
import android.view.View;
import com.junge.algorithmAide.Activity.AddDynamicClass;
import com.junge.algorithmAide.Activity.AppSettingActivity;

/* loaded from: classes.dex */
public class e implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppSettingActivity f2571b;

    public e(AppSettingActivity appSettingActivity) {
        this.f2571b = appSettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent = new Intent();
        intent.putExtra("appName", this.f2571b.A);
        intent.putExtra("packageName", this.f2571b.z);
        intent.setClass(this.f2571b, AddDynamicClass.class);
        this.f2571b.startActivity(intent);
    }
}
