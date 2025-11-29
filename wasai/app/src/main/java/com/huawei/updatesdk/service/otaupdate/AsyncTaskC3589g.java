package com.huawei.updatesdk.service.otaupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.p360a.C3489b;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import com.huawei.updatesdk.p353a.p363b.p368d.AsyncTaskC3520b;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3517c;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d;
import com.huawei.updatesdk.service.p370a.C3523a;
import com.huawei.updatesdk.service.p371b.p372a.C3527a;
import com.huawei.updatesdk.service.p371b.p372a.C3529b;
import com.huawei.updatesdk.service.p371b.p372a.C3532c;
import com.huawei.updatesdk.service.p375e.p376a.C3550b;
import com.huawei.updatesdk.service.p377f.C3554c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huawei.updatesdk.service.otaupdate.g */
/* loaded from: classes.dex */
public class AsyncTaskC3589g extends AsyncTask<Void, Void, C3518d> {

    /* renamed from: a */
    private Context f16675a;

    /* renamed from: b */
    private AbstractC3579a f16676b;

    /* renamed from: c */
    private C3580b f16677c;

    /* renamed from: d */
    private Toast f16678d;

    /* renamed from: e */
    private boolean f16679e = false;

    /* renamed from: f */
    private List<String> f16680f = new ArrayList();

    /* renamed from: g */
    private AsyncTaskC3520b f16681g;

    public AsyncTaskC3589g(Context context, C3580b bVar, AbstractC3579a aVar) {
        this.f16677c = bVar;
        this.f16675a = context;
        this.f16676b = aVar;
        C3594j.m7339a().m7337a(bVar.m7394a());
        if (TextUtils.isEmpty(C3594j.m7339a().m7336b())) {
            C3594j.m7339a().m7333c(bVar.m7393b());
        }
    }

    /* renamed from: a */
    private PackageInfo m7361a(Context context, String str) {
        PackageInfo a = C3554c.m7466a(str, context);
        if (a != null) {
            return a;
        }
        PackageInfo packageInfo = new PackageInfo();
        packageInfo.packageName = str;
        packageInfo.versionName = "1.0";
        packageInfo.versionCode = 1;
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.targetSdkVersion = 19;
        packageInfo.applicationInfo = applicationInfo;
        return packageInfo;
    }

    /* renamed from: a */
    private C3518d m7360a(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            arrayList.add(m7361a(context, str));
        }
        C3529b a = C3529b.m7550a(arrayList);
        a.m7554a(0);
        if (isCancelled()) {
            Log.w("CheckOtaAndUpdataTask", "UpdateSDK task is canceled and return empty upgradeInfo");
            return null;
        }
        this.f16681g = new AsyncTaskC3520b(a, null);
        return this.f16681g.m7628a();
    }

    /* renamed from: a */
    private void m7362a(Context context, C3527a aVar) {
        if (context != null) {
            Intent intent = new Intent(context, AppUpdateActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("app_update_parm", aVar);
            bundle.putBoolean("app_must_btn", this.f16677c.m7390e());
            intent.putExtras(bundle);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            try {
                context.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                C3484a.m7777d("CheckOtaAndUpdataTask", "go AppUpdateActivity error: " + e.toString());
            }
        }
    }

    /* renamed from: a */
    private void m7358a(List<C3527a> list) {
        if (!C3597k.m7327a(list)) {
            for (C3527a aVar : list) {
                if (aVar != null && !TextUtils.isEmpty(aVar.m7579d())) {
                    aVar.m7582a(aVar.m7579d());
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m7363a() {
        return !this.f16679e && TextUtils.isEmpty(this.f16677c.m7392c()) && C3597k.m7327a(this.f16677c.m7389f());
    }

    /* renamed from: b */
    private void m7356b() {
        Toast toast = this.f16678d;
        if (toast != null) {
            toast.cancel();
        }
    }

    /* renamed from: b */
    private void m7355b(C3518d dVar) {
        if (this.f16676b != null) {
            Intent intent = new Intent();
            intent.putExtra("status", 6);
            if (dVar.m7630e() != null) {
                intent.putExtra("failcause", dVar.m7630e().ordinal());
            }
            intent.putExtra("failreason", dVar.m7629f());
            intent.putExtra("responsecode", dVar.m7632c());
            this.f16676b.mo7397a(intent);
            this.f16676b.mo7396b(dVar.m7634b());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C3518d doInBackground(Void... voidArr) {
        C3484a.m7781a("CheckOtaAndUpdataTask", "CheckOtaAndUpdataTask doInBackground");
        C3550b.m7479a(this);
        if (Build.VERSION.SDK_INT >= 24 || C3489b.m7756d() == 0 || C3554c.m7469a(C3504a.m7692a().m7690b()) != C3554c.EnumC3555a.NOT_INSTALLED || C3554c.m7462c()) {
            C3594j.m7339a().m7338a(this.f16675a);
            C3517c.m7644a(C3489b.m7765a(this.f16675a, C3593i.m7343c(this.f16675a, "upsdk_store_url")));
            String c = this.f16677c.m7392c();
            if (TextUtils.isEmpty(c)) {
                c = this.f16675a.getPackageName();
            }
            if (!C3597k.m7327a(this.f16677c.m7389f())) {
                this.f16680f.addAll(this.f16677c.m7389f());
            } else if (!TextUtils.isEmpty(c)) {
                this.f16680f.add(c);
            }
            C3523a.m7603a().m7601a(C3594j.m7339a().m7334c());
            return m7360a(this.f16675a, this.f16680f);
        }
        C3484a.m7781a("CheckOtaAndUpdataTask", "api <24,HiApp not installed and no permission");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(C3518d dVar) {
        C3550b.m7480a().remove(this);
        m7356b();
        if (dVar != null) {
            int c = dVar.m7632c();
            ArrayList<C3527a> arrayList = null;
            if (dVar.m7634b() == 0 && dVar.m7631d() == 0) {
                C3532c cVar = (C3532c) dVar;
                arrayList = cVar.f16558a;
                if (!C3597k.m7327a(cVar.f16559b)) {
                    C3527a aVar = cVar.f16559b.get(0);
                    Log.w("CheckOtaAndUpdataTask", "UpdateSDK get update info is not recommend,reason: " + aVar.m7557z() + ",is same signature: " + aVar.m7570m());
                }
                m7358a(arrayList);
                if (C3597k.m7327a(arrayList) && this.f16676b != null) {
                    Intent intent = new Intent();
                    intent.putExtra("status", 3);
                    intent.putExtra("responsecode", c);
                    this.f16676b.mo7397a(intent);
                }
            } else {
                m7355b(dVar);
                C3484a.m7777d("CheckOtaAndUpdataTask", "get app update msg failed,responseCode is " + dVar.m7634b());
            }
            if (!C3597k.m7327a(arrayList)) {
                C3527a aVar2 = arrayList.get(0);
                if (this.f16676b != null) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("updatesdk_update_info", (Serializable) aVar2);
                    intent2.putParcelableArrayListExtra("updatesdk_update_info_list", arrayList);
                    intent2.putExtra("status", 7);
                    intent2.putExtra("responsecode", c);
                    this.f16676b.mo7397a(intent2);
                }
                if (aVar2 != null) {
                    Log.i("CheckOtaAndUpdataTask", "ApkUpgradeInfo,version = " + aVar2.m7575h() + ",versionCode = " + aVar2.m7564s() + ",detailId = " + aVar2.m7559x() + ",devType = " + aVar2.m7584A() + ",oldVersionCode = " + aVar2.m7565r());
                } else {
                    Log.e("CheckOtaAndUpdataTask", "info == null");
                }
                if (this.f16677c.m7391d()) {
                    m7362a(this.f16675a, aVar2);
                }
            } else if (m7363a()) {
                Context context = this.f16675a;
                Toast.makeText(context, C3593i.m7344b(context, "upsdk_update_check_no_new_version"), 0).show();
            }
        } else if (this.f16676b != null) {
            Intent intent3 = new Intent();
            intent3.putExtra("status", 3);
            this.f16676b.mo7397a(intent3);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        AsyncTaskC3520b bVar = this.f16681g;
        if (bVar != null) {
            bVar.m7614d();
        }
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        C3588f.m7368a().m7365a(this.f16676b);
        if (m7363a()) {
            Context context = this.f16675a;
            this.f16678d = Toast.makeText(context, C3593i.m7344b(context, "upsdk_checking_update_prompt"), 1);
            this.f16678d.show();
        }
    }
}
