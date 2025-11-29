package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.n */
/* loaded from: classes.dex */
public class C3593n extends AbstractC3591l<InputStream> {

    /* renamed from: d */
    private static final UriMatcher f14237d;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f14237d = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public C3593n(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    /* renamed from: h */
    private InputStream m14872h(Uri uri, ContentResolver contentResolver) {
        int match = f14237d.match(uri);
        if (match != 1) {
            if (match == 3) {
                return m14871i(contentResolver, uri);
            }
            if (match != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri lookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (lookupContact != null) {
            return m14871i(contentResolver, lookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* renamed from: i */
    private InputStream m14871i(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: a */
    public Class<InputStream> mo8356a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3591l
    /* renamed from: f */
    public void mo14876c(InputStream inputStream) {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3591l
    /* renamed from: g */
    public InputStream mo14875d(Uri uri, ContentResolver contentResolver) {
        InputStream m14872h = m14872h(uri, contentResolver);
        if (m14872h != null) {
            return m14872h;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }
}
