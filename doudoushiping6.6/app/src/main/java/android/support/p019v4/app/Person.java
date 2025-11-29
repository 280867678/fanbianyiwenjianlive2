package android.support.p019v4.app;

import android.app.Person;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.RestrictTo;
import android.support.p019v4.graphics.drawable.IconCompat;

/* renamed from: android.support.v4.app.Person */
/* loaded from: classes3.dex */
public class Person {
    private static final String ICON_KEY = "icon";
    private static final String IS_BOT_KEY = "isBot";
    private static final String IS_IMPORTANT_KEY = "isImportant";
    private static final String KEY_KEY = "key";
    private static final String NAME_KEY = "name";
    private static final String URI_KEY = "uri";
    @AbstractC0209ag
    IconCompat mIcon;
    boolean mIsBot;
    boolean mIsImportant;
    @AbstractC0209ag
    String mKey;
    @AbstractC0209ag
    CharSequence mName;
    @AbstractC0209ag
    String mUri;

    @AbstractC0208af
    public static Person fromBundle(@AbstractC0208af Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        return new Builder().setName(bundle.getCharSequence("name")).setIcon(bundle2 != null ? IconCompat.createFromBundle(bundle2) : null).setUri(bundle.getString(URI_KEY)).setKey(bundle.getString("key")).setBot(bundle.getBoolean(IS_BOT_KEY)).setImportant(bundle.getBoolean(IS_IMPORTANT_KEY)).build();
    }

    @AbstractC0213ak(m72229a = 28)
    @AbstractC0208af
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public static Person fromAndroidPerson(@AbstractC0208af android.app.Person person) {
        return new Builder().setName(person.getName()).setIcon(person.getIcon() != null ? IconCompat.createFromIcon(person.getIcon()) : null).setUri(person.getUri()).setKey(person.getKey()).setBot(person.isBot()).setImportant(person.isImportant()).build();
    }

    Person(Builder builder) {
        this.mName = builder.mName;
        this.mIcon = builder.mIcon;
        this.mUri = builder.mUri;
        this.mKey = builder.mKey;
        this.mIsBot = builder.mIsBot;
        this.mIsImportant = builder.mIsImportant;
    }

    @AbstractC0208af
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.mName);
        IconCompat iconCompat = this.mIcon;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.toBundle() : null);
        bundle.putString(URI_KEY, this.mUri);
        bundle.putString("key", this.mKey);
        bundle.putBoolean(IS_BOT_KEY, this.mIsBot);
        bundle.putBoolean(IS_IMPORTANT_KEY, this.mIsImportant);
        return bundle;
    }

    @AbstractC0208af
    public Builder toBuilder() {
        return new Builder(this);
    }

    @AbstractC0213ak(m72229a = 28)
    @AbstractC0208af
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public android.app.Person toAndroidPerson() {
        return new Person.Builder().setName(getName()).setIcon(getIcon() != null ? getIcon().toIcon() : null).setUri(getUri()).setKey(getKey()).setBot(isBot()).setImportant(isImportant()).build();
    }

    @AbstractC0209ag
    public CharSequence getName() {
        return this.mName;
    }

    @AbstractC0209ag
    public IconCompat getIcon() {
        return this.mIcon;
    }

    @AbstractC0209ag
    public String getUri() {
        return this.mUri;
    }

    @AbstractC0209ag
    public String getKey() {
        return this.mKey;
    }

    public boolean isBot() {
        return this.mIsBot;
    }

    public boolean isImportant() {
        return this.mIsImportant;
    }

    /* renamed from: android.support.v4.app.Person$Builder */
    /* loaded from: classes3.dex */
    public static class Builder {
        @AbstractC0209ag
        IconCompat mIcon;
        boolean mIsBot;
        boolean mIsImportant;
        @AbstractC0209ag
        String mKey;
        @AbstractC0209ag
        CharSequence mName;
        @AbstractC0209ag
        String mUri;

        public Builder() {
        }

        Builder(Person person) {
            this.mName = person.mName;
            this.mIcon = person.mIcon;
            this.mUri = person.mUri;
            this.mKey = person.mKey;
            this.mIsBot = person.mIsBot;
            this.mIsImportant = person.mIsImportant;
        }

        @AbstractC0208af
        public Builder setName(@AbstractC0209ag CharSequence charSequence) {
            this.mName = charSequence;
            return this;
        }

        @AbstractC0208af
        public Builder setIcon(@AbstractC0209ag IconCompat iconCompat) {
            this.mIcon = iconCompat;
            return this;
        }

        @AbstractC0208af
        public Builder setUri(@AbstractC0209ag String str) {
            this.mUri = str;
            return this;
        }

        @AbstractC0208af
        public Builder setKey(@AbstractC0209ag String str) {
            this.mKey = str;
            return this;
        }

        @AbstractC0208af
        public Builder setBot(boolean z) {
            this.mIsBot = z;
            return this;
        }

        @AbstractC0208af
        public Builder setImportant(boolean z) {
            this.mIsImportant = z;
            return this;
        }

        @AbstractC0208af
        public Person build() {
            return new Person(this);
        }
    }
}
