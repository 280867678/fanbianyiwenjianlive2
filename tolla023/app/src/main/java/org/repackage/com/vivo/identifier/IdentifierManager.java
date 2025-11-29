package org.repackage.com.vivo.identifier;

import android.database.ContentObserver;
import android.util.Log;

/* loaded from: classes2.dex */
public class IdentifierIdObserver extends ContentObserver {

    /* renamed from: a */
    private static final String f31813a = "VMS_IDLG_SDK_Observer";

    /* renamed from: b */
    private String f31814b;

    /* renamed from: c */
    private int f31815c;

    /* renamed from: d */
    private IdentifierIdClient f31816d;

    public IdentifierIdObserver(IdentifierIdClient identifierIdClient, int i, String str) {
        super(null);
        this.f31816d = identifierIdClient;
        this.f31815c = i;
        this.f31814b = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        IdentifierIdClient identifierIdClient = this.f31816d;
        if (identifierIdClient != null) {
            identifierIdClient.m59a(this.f31815c, this.f31814b);
        } else {
            Log.e(f31813a, "mIdentifierIdClient is null");
        }
    }
}
