package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.ads.internal.zzt;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzdak extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public final Context zza;
    public View zzb;

    public zzdak(Context context) {
        super(context);
        this.zza = context;
    }

    public static zzdak zza(Context context, View view, zzfdn zzfdnVar) {
        Resources resources;
        DisplayMetrics displayMetrics;
        zzdak zzdakVar = new zzdak(context);
        if (!(zzfdnVar.zzv.isEmpty() || (resources = zzdakVar.zza.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null)) {
            zzfdo zzfdoVar = zzfdnVar.zzv.get(0);
            float f = displayMetrics.density;
            zzdakVar.setLayoutParams(new FrameLayout.LayoutParams((int) (zzfdoVar.zza * f), (int) (zzfdoVar.zzb * f)));
        }
        zzdakVar.zzb = view;
        zzdakVar.addView(view);
        zzt.zzx();
        zzcjz.zzb(zzdakVar, zzdakVar);
        zzt.zzx();
        zzcjz.zza(zzdakVar, zzdakVar);
        JSONObject jSONObject = zzfdnVar.zzaf;
        RelativeLayout relativeLayout = new RelativeLayout(zzdakVar.zza);
        JSONObject optJSONObject = jSONObject.optJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
        if (optJSONObject != null) {
            zzdakVar.zzc(optJSONObject, relativeLayout, 10);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("footer");
        if (optJSONObject2 != null) {
            zzdakVar.zzc(optJSONObject2, relativeLayout, 12);
        }
        zzdakVar.addView(relativeLayout);
        return zzdakVar;
    }

    private final int zzb(double d) {
        zzbgo.zzb();
        return zzcis.zzs(this.zza, (int) d);
    }

    private final void zzc(JSONObject jSONObject, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(this.zza);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        int zzb = zzb(jSONObject.optDouble("padding", 0.0d));
        textView.setPadding(0, zzb, 0, zzb);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, zzb(jSONObject.optDouble("height", 15.0d)));
        layoutParams.addRule(i);
        relativeLayout.addView(textView, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY(-iArr[1]);
    }
}
