package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class StreamLocalUriFetcher extends LocalUriFetcher<InputStream> {

    /* renamed from: d */
    public static final UriMatcher f11444d = new UriMatcher(-1);

    static {
        f11444d.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        f11444d.addURI("com.android.contacts", "contacts/lookup/*", 1);
        f11444d.addURI("com.android.contacts", "contacts/#/photo", 2);
        f11444d.addURI("com.android.contacts", "contacts/#", 3);
        f11444d.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        f11444d.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public StreamLocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    /* renamed from: b */
    public final InputStream m32989b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int match = f11444d.match(uri);
        if (match != 1) {
            if (match == 3) {
                return m32993a(contentResolver, uri);
            }
            if (match != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri lookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (lookupContact != null) {
            return m32993a(contentResolver, lookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.data.LocalUriFetcher
    /* renamed from: a */
    public InputStream mo32992a(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream b = m32989b(uri, contentResolver);
        if (b != null) {
            return b;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    /* renamed from: a */
    public final InputStream m32993a(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo32990a(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo14519a() {
        return InputStream.class;
    }
}
