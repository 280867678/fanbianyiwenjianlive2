package com.slzhibo.library.utils.permission.request;

import android.app.Dialog;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.util.Log;
import java.util.ArrayList;
import java.util.Set;
import p067e.slzhibo.library.utils.permission.PermissionX;
import p067e.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import p067e.slzhibo.library.utils.permission.request.ChainTask;
import p067e.slzhibo.library.utils.permission.request.PermissionBuilder;

/* loaded from: classes2.dex */
public class InvisibleFragment extends Fragment {

    /* renamed from: b */
    public PermissionBuilder f9754b;

    /* renamed from: c */
    public ChainTask f9755c;

    /* renamed from: a */
    public void m13124a(PermissionBuilder eVar, Set<String> set, ChainTask bVar) {
        this.f9754b = eVar;
        this.f9755c = bVar;
        requestPermissions((String[]) set.toArray(new String[0]), 1);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && m13122q()) {
            this.f9755c.mo1198a(new ArrayList(this.f9754b.f20280m));
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        Dialog dialog;
        super.onDestroy();
        if (m13122q() && (dialog = this.f9754b.f20270c) != null && dialog.isShowing()) {
            this.f9754b.f20270c.dismiss();
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            m13123a(strArr, iArr);
        } else if (i == 2) {
            m13121r();
        }
    }

    /* renamed from: q */
    public final boolean m13122q() {
        if (this.f9754b != null && this.f9755c != null) {
            return true;
        }
        Log.w("PermissionX", "PermissionBuilder and ChainTask should not be null at this time, so we can do nothing in this case.");
        return false;
    }

    /* renamed from: r */
    public final void m13121r() {
        if (!m13122q()) {
            return;
        }
        if (PermissionX.m1213a(getContext(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            this.f9754b.f20276i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f9754b.f20277j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f9754b.f20278k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f9755c.mo1207a();
            return;
        }
        boolean shouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
        PermissionBuilder eVar = this.f9754b;
        boolean z = false;
        if (!(eVar.f20282o == null && eVar.f20283p == null) && shouldShowRequestPermissionRationale) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            PermissionBuilder eVar2 = this.f9754b;
            ExplainReasonCallbackWithBeforeParam bVar = eVar2.f20283p;
            if (bVar != null) {
                bVar.m1210a(this.f9755c.mo1206b(), arrayList, false);
            } else {
                eVar2.f20282o.m1211a(this.f9755c.mo1206b(), arrayList);
            }
        } else if (this.f9754b.f20284q == null || shouldShowRequestPermissionRationale) {
            z = true;
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f9754b.f20284q.m1209a(this.f9755c.mo1205c(), arrayList2);
        }
        if (z || !this.f9754b.f20275h) {
            this.f9755c.mo1207a();
        }
    }

    /* renamed from: a */
    public void m13125a(PermissionBuilder eVar, ChainTask bVar) {
        this.f9754b = eVar;
        this.f9755c = bVar;
        requestPermissions(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 2);
    }

    /* renamed from: a */
    public final void m13123a(@NonNull String[] strArr, @NonNull int[] iArr) {
        if (m13122q()) {
            this.f9754b.f20276i.clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                if (iArr[i] == 0) {
                    this.f9754b.f20276i.add(str);
                    this.f9754b.f20277j.remove(str);
                    this.f9754b.f20278k.remove(str);
                } else if (shouldShowRequestPermissionRationale(str)) {
                    arrayList.add(strArr[i]);
                    this.f9754b.f20277j.add(str);
                } else {
                    arrayList2.add(strArr[i]);
                    this.f9754b.f20278k.add(str);
                    this.f9754b.f20277j.remove(str);
                }
            }
            ArrayList<String> arrayList3 = new ArrayList();
            arrayList3.addAll(this.f9754b.f20277j);
            arrayList3.addAll(this.f9754b.f20278k);
            for (String str2 : arrayList3) {
                if (PermissionX.m1213a(getContext(), str2)) {
                    this.f9754b.f20277j.remove(str2);
                    this.f9754b.f20276i.add(str2);
                }
            }
            boolean z = true;
            if (this.f9754b.f20276i.size() == this.f9754b.f20271d.size()) {
                this.f9755c.mo1207a();
                return;
            }
            PermissionBuilder eVar = this.f9754b;
            if (!(eVar.f20282o == null && eVar.f20283p == null) && !arrayList.isEmpty()) {
                PermissionBuilder eVar2 = this.f9754b;
                ExplainReasonCallbackWithBeforeParam bVar = eVar2.f20283p;
                if (bVar != null) {
                    bVar.m1210a(this.f9755c.mo1206b(), new ArrayList(this.f9754b.f20277j), false);
                } else {
                    eVar2.f20282o.m1211a(this.f9755c.mo1206b(), new ArrayList(this.f9754b.f20277j));
                }
                this.f9754b.f20279l.addAll(arrayList2);
            } else {
                if (this.f9754b.f20284q != null && (!arrayList2.isEmpty() || !this.f9754b.f20279l.isEmpty())) {
                    this.f9754b.f20279l.clear();
                    this.f9754b.f20284q.m1209a(this.f9755c.mo1205c(), new ArrayList(this.f9754b.f20278k));
                }
                if (!z || !this.f9754b.f20275h) {
                    this.f9755c.mo1207a();
                }
                this.f9754b.f20275h = false;
            }
            z = false;
            if (!z) {
            }
            this.f9755c.mo1207a();
            this.f9754b.f20275h = false;
        }
    }
}
