package com.p271e.p272a;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.f */
/* loaded from: classes.dex */
public class ContactsPhotoRequestHandler extends RequestHandler {

    /* renamed from: a */
    private static final UriMatcher f14649a = new UriMatcher(-1);

    /* renamed from: b */
    private final Context f14650b;

    static {
        f14649a.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        f14649a.addURI("com.android.contacts", "contacts/lookup/*", 1);
        f14649a.addURI("com.android.contacts", "contacts/#/photo", 2);
        f14649a.addURI("com.android.contacts", "contacts/#", 3);
        f14649a.addURI("com.android.contacts", "display_photo/#", 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ContactsPhotoRequestHandler(Context context) {
        this.f14650b = context;
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public boolean mo10041a(C2999w wVar) {
        Uri uri = wVar.f14768d;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && f14649a.match(wVar.f14768d) != -1;
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
        InputStream b = m10154b(wVar);
        if (b != null) {
            return new RequestHandler.C3002a(b, Picasso.EnumC2994d.DISK);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private InputStream m10154b(C2999w wVar) throws IOException {
        ContentResolver contentResolver = this.f14650b.getContentResolver();
        Uri uri = wVar.f14768d;
        switch (f14649a.match(uri)) {
            case 1:
                uri = ContactsContract.Contacts.lookupContact(contentResolver, uri);
                if (uri == null) {
                    return null;
                }
                break;
            case 2:
            case 4:
                return contentResolver.openInputStream(uri);
            case 3:
                break;
            default:
                throw new IllegalStateException("Invalid uri: " + uri);
        }
        if (Build.VERSION.SDK_INT < 14) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri);
        }
        return C2978a.m10153a(contentResolver, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ContactsPhotoRequestHandler.java */
    @TargetApi(14)
    /* renamed from: com.e.a.f$a */
    /* loaded from: classes.dex */
    public static class C2978a {
        /* renamed from: a */
        static InputStream m10153a(ContentResolver contentResolver, Uri uri) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        }
    }
}
