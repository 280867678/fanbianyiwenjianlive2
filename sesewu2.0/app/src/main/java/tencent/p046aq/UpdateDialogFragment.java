package tencent.p046aq;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.daimajia.numberprogressbar.NumberProgressBar;
import com.qq.ssw.v2.api.model.AppUpdateInfo;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p049at.C0969e;
import tencent.p109cq.VAppData;
import tencent.p302j.AppCompatDialogFragment;
import tencent.p438nb.DownInfo;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p531qb.DownData;
import tencent.p562rb.OkHttpUtils;
import tencent.p593sb.C5270d;
import tencent.p605sn.XJUtil;
import tencent.p676v1.C5708a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.aq.e */
/* loaded from: classes.dex */
public final class UpdateDialogFragment extends AppCompatDialogFragment implements C5270d.AbstractC5271a {

    /* renamed from: y0 */
    public static final /* synthetic */ int f5636y0 = 0;

    /* renamed from: v0 */
    public AppUpdateInfo f5638v0;

    /* renamed from: w0 */
    public boolean f5639w0;

    /* renamed from: u0 */
    public Map<Integer, View> f5637u0 = new LinkedHashMap();

    /* renamed from: x0 */
    public String f5640x0 = "";

    @Override // tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        ((NumberProgressBar) m9855e1(R.id.app_download_progress_bar)).setVisibility(8);
        AppUpdateInfo appUpdateInfo = this.f5638v0;
        if (appUpdateInfo != null) {
            if (appUpdateInfo.getForced()) {
                ((Button) m9855e1(R.id.btn_force_update)).setVisibility(0);
                ((Button) m9855e1(R.id.btn_cancel_update)).setVisibility(8);
                ((Button) m9855e1(R.id.btn_update_now)).setVisibility(8);
            } else {
                ((Button) m9855e1(R.id.btn_force_update)).setVisibility(8);
                ((Button) m9855e1(R.id.btn_cancel_update)).setVisibility(0);
                ((Button) m9855e1(R.id.btn_update_now)).setVisibility(0);
            }
            TextView textView = (TextView) m9855e1(R.id.update_title);
            AppUpdateInfo appUpdateInfo2 = this.f5638v0;
            if (appUpdateInfo2 != null) {
                textView.setText(C5964j.m2149i("发现新版本V", appUpdateInfo2.getLastVer()));
                TextView textView2 = (TextView) m9855e1(R.id.update_desc);
                AppUpdateInfo appUpdateInfo3 = this.f5638v0;
                if (appUpdateInfo3 != null) {
                    textView2.setText(appUpdateInfo3.getContent());
                    TextView textView3 = (TextView) m9855e1(R.id.update_guan_wang);
                    AppUpdateInfo appUpdateInfo4 = this.f5638v0;
                    if (appUpdateInfo4 != null) {
                        textView3.setText(C5964j.m2149i("官网地址: ", appUpdateInfo4.getNavigateUrl()));
                        ((TextView) m9855e1(R.id.update_guan_wang)).setOnClickListener(new View.OnClickListener() { // from class: tencent.aq.b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                UpdateDialogFragment eVar = UpdateDialogFragment.this;
                                int i = UpdateDialogFragment.f5636y0;
                                C5964j.m2153e(eVar, "this$0");
                                ActivityC6903p K0 = eVar.m950K0();
                                AppUpdateInfo appUpdateInfo5 = eVar.f5638v0;
                                if (appUpdateInfo5 != null) {
                                    C5708a.m2935B0(K0, appUpdateInfo5.getNavigateUrl());
                                } else {
                                    C5964j.m2147k("appUpdateInfo");
                                    throw null;
                                }
                            }
                        });
                        ((Button) m9855e1(R.id.btn_force_update)).setOnClickListener(new View.OnClickListener() { // from class: tencent.aq.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                UpdateDialogFragment eVar = UpdateDialogFragment.this;
                                int i = UpdateDialogFragment.f5636y0;
                                C5964j.m2153e(eVar, "this$0");
                                if (eVar.f5639w0) {
                                    ActivityC6903p K0 = eVar.m950K0();
                                    AppUpdateInfo appUpdateInfo5 = eVar.f5638v0;
                                    if (appUpdateInfo5 != null) {
                                        C5708a.m2935B0(K0, appUpdateInfo5.getNavigateUrl());
                                    } else {
                                        C5964j.m2147k("appUpdateInfo");
                                        throw null;
                                    }
                                } else if (!C0969e.m9843i(eVar.f5640x0)) {
                                    Intent y = OkHttpUtils.m3770y(eVar.m950K0(), eVar.f5640x0);
                                    if (y == null) {
                                        AnimatorSetCompat.m2317s0("安装失败");
                                    } else {
                                        eVar.m926W0(y);
                                    }
                                } else {
                                    eVar.m9854f1();
                                }
                            }
                        });
                        ((Button) m9855e1(R.id.btn_update_now)).setOnClickListener(new View.OnClickListener() { // from class: tencent.aq.a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                UpdateDialogFragment eVar = UpdateDialogFragment.this;
                                int i = UpdateDialogFragment.f5636y0;
                                C5964j.m2153e(eVar, "this$0");
                                eVar.m9854f1();
                            }
                        });
                        ((Button) m9855e1(R.id.btn_cancel_update)).setOnClickListener(new View.OnClickListener() { // from class: tencent.aq.d
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                UpdateDialogFragment eVar = UpdateDialogFragment.this;
                                int i = UpdateDialogFragment.f5636y0;
                                C5964j.m2153e(eVar, "this$0");
                                eVar.mo975Y0();
                            }
                        });
                        return;
                    }
                    C5964j.m2147k("appUpdateInfo");
                    throw null;
                }
                C5964j.m2147k("appUpdateInfo");
                throw null;
            }
            C5964j.m2147k("appUpdateInfo");
            throw null;
        }
        C5964j.m2147k("appUpdateInfo");
        throw null;
    }

    @Override // tencent.p302j.AppCompatDialogFragment, tencent.p768y0.DialogFragment
    /* renamed from: a1 */
    public Dialog mo493a1(Bundle bundle) {
        Dialog a1 = super.mo493a1(bundle);
        C5964j.m2154d(a1, "super.onCreateDialog(savedInstanceState)");
        Window window = a1.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
        }
        return a1;
    }

    /* renamed from: e1 */
    public View m9855e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5637u0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        Bundle bundle2 = this.f26013f;
        if (bundle2 != null) {
            Parcelable parcelable = bundle2.getParcelable("key_activity_param_1");
            C5964j.m2155c(parcelable);
            C5964j.m2154d(parcelable, "getParcelable<AppUpdateI…>(KEY_ACTIVITY_PARAM_1)!!");
            this.f5638v0 = (AppUpdateInfo) parcelable;
        }
    }

    /* renamed from: f1 */
    public final void m9854f1() {
        if (!AbstractApplicationC3661k.f15444c.getPackageManager().canRequestPackageInstalls()) {
            ActivityC6903p K0 = m950K0();
            AppUpdateInfo appUpdateInfo = this.f5638v0;
            if (appUpdateInfo != null) {
                C5708a.m2935B0(K0, appUpdateInfo.getDownloadUrl());
                AppUpdateInfo appUpdateInfo2 = this.f5638v0;
                if (appUpdateInfo2 == null) {
                    C5964j.m2147k("appUpdateInfo");
                    throw null;
                } else if (!appUpdateInfo2.getForced()) {
                    mo975Y0();
                }
            } else {
                C5964j.m2147k("appUpdateInfo");
                throw null;
            }
        } else {
            ((Button) m9855e1(R.id.btn_force_update)).setVisibility(8);
            ((Button) m9855e1(R.id.btn_cancel_update)).setVisibility(8);
            ((Button) m9855e1(R.id.btn_update_now)).setVisibility(8);
            ((NumberProgressBar) m9855e1(R.id.app_download_progress_bar)).setVisibility(0);
            DownData aVar = new DownData();
            aVar.f18103d = XJUtil.m3484B(R.string.app_name);
            aVar.f18102c = "com.qq.ssw6";
            AppUpdateInfo appUpdateInfo3 = this.f5638v0;
            if (appUpdateInfo3 != null) {
                aVar.f18100a = appUpdateInfo3.getHref();
                AppUpdateInfo appUpdateInfo4 = this.f5638v0;
                if (appUpdateInfo4 != null) {
                    aVar.f18101b = appUpdateInfo4.getFileHash();
                    VAppData dVar = new VAppData();
                    dVar.apkDownloadInfo = aVar;
                    C5270d dVar2 = C5270d.f20203h;
                    dVar2.f20209f = this;
                    dVar2.m3525d(dVar);
                    return;
                }
                C5964j.m2147k("appUpdateInfo");
                throw null;
            }
            C5964j.m2147k("appUpdateInfo");
            throw null;
        }
    }

    @Override // tencent.p593sb.C5270d.AbstractC5271a
    /* renamed from: i */
    public void mo3524i(DownInfo aVar) {
        C5270d dVar = C5270d.f20203h;
        dVar.f20209f = null;
        dVar.m3528a();
        ((NumberProgressBar) m9855e1(R.id.app_download_progress_bar)).setVisibility(8);
        ((Button) m9855e1(R.id.btn_force_update)).setText("自动下载失败，点击更新");
        ((Button) m9855e1(R.id.btn_force_update)).setVisibility(0);
        this.f5639w0 = true;
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C5964j.m2153e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.update_dialog, viewGroup);
        this.f25976k0 = false;
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        return inflate;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f5637u0.clear();
    }

    @Override // tencent.p593sb.C5270d.AbstractC5271a
    /* renamed from: n */
    public void mo3523n(DownInfo aVar, Boolean bool) {
        C5964j.m2155c(aVar);
        String str = aVar.f14755b;
        C5964j.m2154d(str, "downInfo!!.savePath");
        this.f5640x0 = str;
        ((NumberProgressBar) m9855e1(R.id.app_download_progress_bar)).setProgress(100);
        Intent y = OkHttpUtils.m3770y(m950K0(), this.f5640x0);
        if (y == null) {
            AnimatorSetCompat.m2317s0("安装失败");
        } else {
            m926W0(y);
        }
        C5270d dVar = C5270d.f20203h;
        dVar.f20209f = null;
        dVar.m3528a();
        ((Button) m9855e1(R.id.btn_force_update)).setText("立即安装");
        ((Button) m9855e1(R.id.btn_force_update)).setVisibility(0);
        ((NumberProgressBar) m9855e1(R.id.app_download_progress_bar)).setVisibility(8);
    }

    @Override // tencent.p593sb.C5270d.AbstractC5271a
    /* renamed from: u */
    public void mo3522u(int i, DownInfo aVar) {
        ((NumberProgressBar) m9855e1(R.id.app_download_progress_bar)).setProgress(i);
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        Dialog dialog = this.f25981p0;
        C5964j.m2155c(dialog);
        Window window = dialog.getWindow();
        C5964j.m2155c(window);
        C5964j.m2154d(window, "dialog!!.window!!");
        Point point = new Point();
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        C5964j.m2154d(defaultDisplay, "window.windowManager.defaultDisplay");
        defaultDisplay.getSize(point);
        window.setLayout((int) (point.x * 0.8d), -2);
        window.setGravity(17);
        this.f25992D = true;
    }
}
