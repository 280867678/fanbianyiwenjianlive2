package com.bumptech.glide.load.p142a;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.o */
/* loaded from: classes.dex */
public class StreamLocalUriFetcher extends LocalUriFetcher<InputStream> {

    /* renamed from: a */
    private static final int f13251a = 1;

    /* renamed from: b */
    private static final int f13252b = 2;

    /* renamed from: c */
    private static final int f13253c = 3;

    /* renamed from: d */
    private static final int f13254d = 4;

    /* renamed from: e */
    private static final int f13255e = 5;

    /* renamed from: f */
    private static final UriMatcher f13256f = new UriMatcher(-1);

    static {
        f13256f.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        f13256f.addURI("com.android.contacts", "contacts/lookup/*", 1);
        f13256f.addURI("com.android.contacts", "contacts/#/photo", 2);
        f13256f.addURI("com.android.contacts", "contacts/#", 3);
        f13256f.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        f13256f.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public StreamLocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public InputStream mo28409b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream c = m28408c(uri, contentResolver);
        if (c != null) {
            return c;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    /* renamed from: c */
    private InputStream m28408c(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int match = f13256f.match(uri);
        if (match != 1) {
            if (match == 3) {
                return m28413a(contentResolver, uri);
            }
            if (match != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri lookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (lookupContact != null) {
            return m28413a(contentResolver, lookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* renamed from: a */
    private InputStream m28413a(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo28410a(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo11777a() {
        return InputStream.class;
    }
}
