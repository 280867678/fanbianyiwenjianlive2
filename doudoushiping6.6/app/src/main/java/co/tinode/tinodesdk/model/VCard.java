package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class VCard implements Serializable {
    public static final String TYPE_BUSINESS = "BUSINESS";
    public static final String TYPE_HOME = "HOME";
    public static final String TYPE_MOBILE = "MOBILE";
    public static final String TYPE_OTHER = "OTHER";
    public static final String TYPE_PERSONAL = "PERSONAL";
    public static final String TYPE_WORK = "WORK";
    public String appuid;
    public Contact[] email;

    /* renamed from: fn */
    public String f3996fn;
    public Contact[] impp;

    /* renamed from: n */
    public Name f3997n;
    public String name;

    /* renamed from: org  reason: collision with root package name */
    public String f69959org;
    public Photo photo;
    public Contact[] tel;
    public String title;

    /* loaded from: classes2.dex */
    public enum ContactType {
        HOME,
        WORK,
        MOBILE,
        PERSONAL,
        BUSINESS,
        OTHER
    }

    public VCard() {
    }

    public VCard(String str, byte[] bArr) {
        this.f3996fn = str;
        this.photo = new Photo(bArr);
    }

    public VCard(String str, String str2) {
        this.f3996fn = str;
        this.photo = new Photo(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: co.tinode.tinodesdk.model.VCard$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C20121 {
        static final /* synthetic */ int[] $SwitchMap$co$tinode$tinodesdk$model$VCard$ContactType = new int[ContactType.values().length];

        static {
            try {
                $SwitchMap$co$tinode$tinodesdk$model$VCard$ContactType[ContactType.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$VCard$ContactType[ContactType.WORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$VCard$ContactType[ContactType.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$VCard$ContactType[ContactType.PERSONAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$co$tinode$tinodesdk$model$VCard$ContactType[ContactType.BUSINESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static String typeToString(ContactType contactType) {
        if (contactType == null) {
            return null;
        }
        int i = C20121.$SwitchMap$co$tinode$tinodesdk$model$VCard$ContactType[contactType.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? TYPE_OTHER : TYPE_BUSINESS : TYPE_PERSONAL : TYPE_MOBILE : TYPE_WORK : TYPE_HOME;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContactType stringToType(String str) {
        if (str == null) {
            return null;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -2015525726:
                if (str.equals(TYPE_MOBILE)) {
                    c = 2;
                    break;
                }
                break;
            case -364204096:
                if (str.equals(TYPE_BUSINESS)) {
                    c = 4;
                    break;
                }
                break;
            case 2223327:
                if (str.equals(TYPE_HOME)) {
                    c = 0;
                    break;
                }
                break;
            case 2670353:
                if (str.equals(TYPE_WORK)) {
                    c = 1;
                    break;
                }
                break;
            case 1225791040:
                if (str.equals(TYPE_PERSONAL)) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c == 0) {
            return ContactType.HOME;
        }
        if (c == 1) {
            return ContactType.WORK;
        }
        if (c == 2) {
            return ContactType.MOBILE;
        }
        if (c == 3) {
            return ContactType.PERSONAL;
        }
        if (c != 4) {
            return ContactType.OTHER;
        }
        return ContactType.BUSINESS;
    }

    @AbstractC4752n
    public byte[] getPhotoBits() {
        Photo photo = this.photo;
        if (photo == null) {
            return null;
        }
        return photo.data;
    }

    @AbstractC4752n
    public void setPhotoBits(byte[] bArr) {
        this.photo = new Photo(bArr);
    }

    public void addPhone(String str, ContactType contactType) {
        addPhone(str, typeToString(contactType));
    }

    public void addPhone(String str, String str2) {
        this.tel = Contact.append(this.tel, new Contact(str, str2));
    }

    public void addEmail(String str, String str2) {
        this.email = Contact.append(this.email, new Contact(str, str2));
    }

    @AbstractC4752n
    public String getPhoneByType(String str) {
        Contact[] contactArr = this.tel;
        if (contactArr != null) {
            for (Contact contact : contactArr) {
                if (contact.type != null && contact.type.equals(str)) {
                    return contact.uri;
                }
            }
        }
        return null;
    }

    @AbstractC4752n
    public String getPhoneByType(ContactType contactType) {
        return getPhoneByType(typeToString(contactType));
    }

    public static <T extends VCard> T copy(T t, VCard vCard) {
        t.f3996fn = vCard.f3996fn;
        Name name = vCard.f3997n;
        Photo photo = null;
        t.f3997n = name != null ? name.copy() : null;
        t.f69959org = vCard.f69959org;
        t.title = vCard.title;
        t.tel = Contact.copyArray(vCard.tel);
        t.email = Contact.copyArray(vCard.email);
        t.impp = Contact.copyArray(vCard.impp);
        Photo photo2 = vCard.photo;
        if (photo2 != null) {
            photo = photo2.copy();
        }
        t.photo = photo;
        t.appuid = vCard.appuid;
        t.name = vCard.name;
        return t;
    }

    public VCard copy() {
        return copy(new VCard(), this);
    }

    /* loaded from: classes2.dex */
    public static class Name implements Serializable {
        public String additional;
        public String given;
        public String prefix;
        public String suffix;
        public String surname;

        public Name copy() {
            Name name = new Name();
            name.surname = this.surname;
            name.given = this.given;
            name.additional = this.additional;
            name.prefix = this.prefix;
            name.suffix = this.suffix;
            return name;
        }
    }

    /* loaded from: classes2.dex */
    public static class Contact implements Serializable {

        /* renamed from: tp */
        private ContactType f3998tp;
        public String type;
        public String uri;

        public Contact(String str, String str2) {
            this.type = str;
            this.uri = str2;
            this.f3998tp = null;
            this.f3998tp = getType();
        }

        @AbstractC4752n
        public ContactType getType() {
            ContactType contactType = this.f3998tp;
            return contactType != null ? contactType : VCard.stringToType(this.type);
        }

        public Contact copy() {
            return new Contact(this.type, this.uri);
        }

        public static Contact[] copyArray(Contact[] contactArr) {
            if (contactArr == null) {
                return null;
            }
            Contact[] contactArr2 = (Contact[]) Arrays.copyOf(contactArr, contactArr.length);
            for (int i = 0; i < contactArr.length; i++) {
                contactArr2[i] = contactArr[i].copy();
            }
            return contactArr2;
        }

        public static Contact[] append(Contact[] contactArr, Contact contact) {
            Contact[] contactArr2 = contactArr == null ? new Contact[1] : (Contact[]) Arrays.copyOf(contactArr, contactArr.length + 1);
            contactArr2[contactArr2.length - 1] = contact;
            return contactArr2;
        }
    }

    /* loaded from: classes3.dex */
    public static class Photo implements Serializable {
        public byte[] data;
        public String type;
        public String url;

        public Photo() {
        }

        public Photo(byte[] bArr) {
            this.data = bArr;
        }

        public Photo(String str) {
            this.url = str;
        }

        public Photo copy() {
            Photo photo = new Photo();
            photo.data = this.data;
            photo.type = this.type;
            photo.url = this.url;
            return photo;
        }
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getAppuid() {
        return this.appuid;
    }

    public void setAppuid(String str) {
        this.appuid = str;
    }
}
