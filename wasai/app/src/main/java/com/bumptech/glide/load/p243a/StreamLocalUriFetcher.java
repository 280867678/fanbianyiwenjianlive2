package com.bumptech.glide.load.p243a;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.n */
/* loaded from: classes.dex */
public class StreamLocalUriFetcher extends LocalUriFetcher<InputStream> {

    /* renamed from: a */
    private static final UriMatcher f13756a = new UriMatcher(-1);

    static {
        f13756a.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        f13756a.addURI("com.android.contacts", "contacts/lookup/*", 1);
        f13756a.addURI("com.android.contacts", "contacts/#/photo", 2);
        f13756a.addURI("com.android.contacts", "contacts/#", 3);
        f13756a.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        f13756a.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public StreamLocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public InputStream mo11074b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream c = m11073c(uri, contentResolver);
        if (c != null) {
            return c;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    /* renamed from: c */
    private InputStream m11073c(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int match = f13756a.match(uri);
        if (match != 1) {
            if (match == 3) {
                return m11078a(contentResolver, uri);
            }
            if (match != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri lookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (lookupContact != null) {
            return m11078a(contentResolver, lookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* renamed from: a */
    private InputStream m11078a(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo11075a(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo10704a() {
        return InputStream.class;
    }
}
