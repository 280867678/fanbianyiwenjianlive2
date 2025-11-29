package org.repackage.com.vivo.identifier;

import android.database.ContentObserver;
import android.util.Log;

/* loaded from: classes2.dex */
public class IdentifierIdObserver extends ContentObserver {

    /* renamed from: a */
    private static final String f30915a = "VMS_IDLG_SDK_Observer";

    /* renamed from: b */
    private String f30916b;

    /* renamed from: c */
    private int f30917c;

    /* renamed from: d */
    private IdentifierIdClient f30918d;

    public IdentifierIdObserver(IdentifierIdClient identifierIdClient, int i, String str) {
        super(null);
        this.f30918d = identifierIdClient;
        this.f30917c = i;
        this.f30916b = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        IdentifierIdClient identifierIdClient = this.f30918d;
        if (identifierIdClient != null) {
            identifierIdClient.m59a(this.f30917c, this.f30916b);
        } else {
            Log.e(f30915a, "mIdentifierIdClient is null");
        }
    }
}
