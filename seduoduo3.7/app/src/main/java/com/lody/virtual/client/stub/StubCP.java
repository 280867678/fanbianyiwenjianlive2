package com.lody.virtual.client.stub;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.IBinder;
import android.os.Process;
import com.lody.virtual.client.VClientImpl;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.helper.compat.BundleCompat;

/* loaded from: classes2.dex */
public class StubCP extends ContentProvider {

    /* renamed from: com.lody.virtual.client.stub.StubCP$C0 */
    /* loaded from: classes2.dex */
    public static class C4452C0 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C1 */
    /* loaded from: classes2.dex */
    public static class C4453C1 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C10 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C11 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C12 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C13 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C14 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C15 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C16 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C17 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C18 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C19 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C2 */
    /* loaded from: classes2.dex */
    public static class C4454C2 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C20 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C21 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C22 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C23 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C24 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C25 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C26 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C27 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C28 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C29 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C3 */
    /* loaded from: classes2.dex */
    public static class C4455C3 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C30 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C31 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C32 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C33 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C34 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C35 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C36 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C37 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C38 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C39 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C4 */
    /* loaded from: classes2.dex */
    public static class C4456C4 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C40 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C41 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C42 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C43 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C44 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C45 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C46 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C47 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C48 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C49 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C5 */
    /* loaded from: classes2.dex */
    public static class C4457C5 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C50 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C51 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C52 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C53 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C54 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C55 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C56 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C57 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C58 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C59 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C6 */
    /* loaded from: classes2.dex */
    public static class C4458C6 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C60 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C61 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C62 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C63 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C64 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C65 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C66 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C67 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C68 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C69 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C7 */
    /* loaded from: classes2.dex */
    public static class C4459C7 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C70 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C71 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C72 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C73 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C74 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C75 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C76 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C77 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C78 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C79 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C8 */
    /* loaded from: classes2.dex */
    public static class C4460C8 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C80 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C81 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C82 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C83 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C84 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C85 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C86 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C87 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C88 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C89 extends StubCP {
    }

    /* renamed from: com.lody.virtual.client.stub.StubCP$C9 */
    /* loaded from: classes2.dex */
    public static class C4461C9 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C90 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C91 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C92 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C93 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C94 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C95 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C96 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C97 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C98 extends StubCP {
    }

    /* loaded from: classes2.dex */
    public static class C99 extends StubCP {
    }

    private Bundle initProcess(Bundle bundle) {
        ConditionVariable initLock = VirtualCore.get().getInitLock();
        if (initLock != null) {
            initLock.block();
        }
        IBinder binder = BundleCompat.getBinder(bundle, "_VA_|_binder_");
        int i = bundle.getInt("_VA_|_vuid_");
        VClientImpl vClientImpl = VClientImpl.get();
        vClientImpl.initProcess(binder, i);
        Bundle bundle2 = new Bundle();
        BundleCompat.putBinder(bundle2, "_VA_|_client_", vClientImpl.asBinder());
        bundle2.putInt("_VA_|_pid_", Process.myPid());
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if ("_VA_|_init_process_".equals(str)) {
            return initProcess(bundle);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
