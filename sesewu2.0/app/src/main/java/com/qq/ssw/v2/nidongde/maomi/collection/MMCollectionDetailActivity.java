package com.qq.ssw.v2.nidongde.maomi.collection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p569ri.MMCollectionContentFragment;
import tencent.p703vs.C5964j;

/* compiled from: MMCollectionDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.collection.MMCollectionDetailActivity */
/* loaded from: classes.dex */
public final class MMCollectionDetailActivity extends SingleFragmentActivity<MMCollectionContentFragment> {

    /* renamed from: o */
    public String f2863o;

    /* renamed from: p */
    public String f2864p;

    public MMCollectionDetailActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11526C(Context context, String str, String str2) {
        C5964j.m2153e(context, UContent.f3484Q);
        C5964j.m2153e(str, "collectionId");
        C5964j.m2153e(str2, "title");
        Intent intent = new Intent(context, MMCollectionDetailActivity.class);
        intent.putExtra("key_mm_collection_id", str);
        intent.putExtra("key_toolbar_title", str2);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_mm_collection_id");
        C5964j.m2155c(stringExtra);
        this.f2863o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_toolbar_title");
        C5964j.m2155c(stringExtra2);
        this.f2864p = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public MMCollectionContentFragment mo8580z() {
        String str = this.f2863o;
        if (str != null) {
            String str2 = this.f2864p;
            if (str2 != null) {
                C5964j.m2153e(str, "collectionId");
                C5964j.m2153e(str2, "title");
                MMCollectionContentFragment kVar = new MMCollectionContentFragment();
                Bundle bundle = new Bundle();
                bundle.putString("key_mm_collection_id", str);
                bundle.putString("key_toolbar_title", str2);
                kVar.m936R0(bundle);
                return kVar;
            }
            C5964j.m2147k("title");
            throw null;
        }
        C5964j.m2147k("collectionId");
        throw null;
    }
}
