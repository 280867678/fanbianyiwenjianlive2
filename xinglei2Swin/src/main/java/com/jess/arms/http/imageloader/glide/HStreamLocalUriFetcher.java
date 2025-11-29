package com.jess.arms.http.imageloader.glide;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.content.res.Resources;
import android.net.Uri;
import android.provider.ContactsContract.Contacts;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.LocalUriFetcher;
import com.facebook.common.util.UriUtil;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class HStreamLocalUriFetcher extends LocalUriFetcher<InputStream> {
    private static final int ID_CONTACTS_CONTACT = 3;
    private static final int ID_CONTACTS_LOOKUP = 1;
    private static final int ID_CONTACTS_PHOTO = 4;
    private static final int ID_CONTACTS_THUMBNAIL = 2;
    private static final int ID_LOOKUP_BY_PHONE = 5;
    private static final UriMatcher URI_MATCHER = new UriMatcher(-1);
    private Resources mResources;

    static {
        String str = "com.android.contacts";
        URI_MATCHER.addURI(str, "contacts/lookup/*/#", 1);
        URI_MATCHER.addURI(str, "contacts/lookup/*", 1);
        URI_MATCHER.addURI(str, "contacts/#/photo", 2);
        URI_MATCHER.addURI(str, "contacts/#", 3);
        URI_MATCHER.addURI(str, "contacts/#/display_photo", 4);
        URI_MATCHER.addURI(str, "phone_lookup/*", 5);
    }

    public HStreamLocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    public HStreamLocalUriFetcher(ContentResolver contentResolver, Resources resources, Uri uri) {
        super(contentResolver, uri);
        this.mResources = resources;
    }

    protected InputStream loadResource(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        contentResolver = loadResourceFromUri(uri, contentResolver);
        if (contentResolver != null) {
            return contentResolver;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InputStream is null for ");
        stringBuilder.append(uri);
        throw new FileNotFoundException(stringBuilder.toString());
    }

    private InputStream loadResourceFromUri(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("uri:");
        stringBuilder.append(uri.toString());
        Log.i("GGlide", stringBuilder.toString());
        if (uri.toString().startsWith(UriUtil.QUALIFIED_RESOURCE_SCHEME)) {
            return isForUri(uri);
        }
        int match = URI_MATCHER.match(uri);
        if (match != 1) {
            if (match == 3) {
                return openContactPhotoInputStream(contentResolver, uri);
            }
            if (match != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        uri = Contacts.lookupContact(contentResolver, uri);
        if (uri != null) {
            return openContactPhotoInputStream(contentResolver, uri);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    private InputStream isForUri(Uri uri) throws FileNotFoundException {
        String authority = uri.getAuthority();
        List pathSegments = uri.getPathSegments();
        if (pathSegments.size() > 1) {
            String str = (String) pathSegments.get(null);
            return this.mResources.openRawResource(this.mResources.getIdentifier((String) pathSegments.get(1), str, authority));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Uri is error:");
        stringBuilder.append(uri.toString());
        throw new FileNotFoundException(stringBuilder.toString());
    }

    private InputStream openContactPhotoInputStream(ContentResolver contentResolver, Uri uri) {
        return Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    protected void close(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }
}
