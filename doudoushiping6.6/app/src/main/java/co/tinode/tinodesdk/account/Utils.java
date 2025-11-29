package co.tinode.tinodesdk.account;

import android.accounts.Account;
import com.xiaomi.mipush.sdk.C16737c;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class Utils {
    public static final String ACCOUNT_TYPE = "co.tinode.account";
    public static final String DATA_DETAIL = "data3";
    public static final String DATA_PID = "data1";
    public static final String DATA_SUMMARY = "data2";
    public static final int FETCH_EMAIL = 1;
    public static final int FETCH_IM = 4;
    public static final int FETCH_PHONE = 2;
    public static final String MIME_PROFILE = "vnd.android.cursor.item/vnd.tinode.profile";
    public static final String PREFS_HOST_NAME = "pref_hostName";
    public static final String PREFS_USE_TLS = "pref_useTLS";
    public static final String SYNC_AUTHORITY = "com.android.contacts";
    private static final String TAG = "Utils";
    public static final String TAG_LABEL_EMAIL = "email:";
    public static final String TAG_LABEL_PHONE = "tel:";
    public static final String TAG_LABEL_TINODE = "tinode:";
    public static final String TINODE_IM_PROTOCOL = "Tinode";
    public static final String TOKEN_TYPE = "co.tinode.token";

    public static Account createAccount(String str) {
        return new Account(str, ACCOUNT_TYPE);
    }

    public static String hash(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toString(b & 255, 32));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return String.valueOf(str.hashCode());
        }
    }

    /* loaded from: classes2.dex */
    public static class ContactHolder {
        List<String> emails;
        List<String> ims;
        List<String> phones;

        public ContactHolder() {
            this.emails = null;
            this.phones = null;
            this.ims = null;
        }

        public ContactHolder(String[] strArr) {
            this();
            for (String str : strArr) {
                if (str.indexOf(Utils.TAG_LABEL_EMAIL) == 0) {
                    putEmail(str.substring(6));
                } else if (str.indexOf("tel:") == 0) {
                    putPhone(str.substring(4));
                } else if (str.indexOf(Utils.TAG_LABEL_TINODE) == 0) {
                    putIm(str.substring(7));
                }
            }
        }

        public Iterator<String> iterateAll() {
            LinkedList linkedList = new LinkedList();
            List<String> list = this.emails;
            if (list != null) {
                linkedList.addAll(list);
            }
            List<String> list2 = this.phones;
            if (list2 != null) {
                linkedList.addAll(list2);
            }
            List<String> list3 = this.ims;
            if (list3 != null) {
                linkedList.addAll(list3);
            }
            return linkedList.iterator();
        }

        private static void Stringify(List<String> list, String str, StringBuilder sb) {
            if (list != null && list.size() > 0) {
                if (sb.length() > 0) {
                    sb.append(C16737c.f52602r);
                }
                for (String str2 : list) {
                    sb.append(str);
                    sb.append(str2);
                    sb.append(C16737c.f52602r);
                }
                sb.setLength(sb.length() - 1);
            }
        }

        public void putEmail(String str) {
            if (this.emails == null) {
                this.emails = new LinkedList();
            }
            this.emails.add(str);
        }

        public void putPhone(String str) {
            if (this.phones == null) {
                this.phones = new LinkedList();
            }
            this.phones.add(str);
        }

        public void putIm(String str) {
            if (this.ims == null) {
                this.ims = new LinkedList();
            }
            this.ims.add(str);
        }

        public int getEmailCount() {
            List<String> list = this.emails;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public int getPhoneCount() {
            List<String> list = this.phones;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public int getImCount() {
            List<String> list = this.ims;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String getEmail() {
            List<String> list = this.emails;
            if (list != null) {
                return list.get(0);
            }
            return null;
        }

        public String getPhone() {
            List<String> list = this.phones;
            if (list != null) {
                return list.get(0);
            }
            return null;
        }

        public String getIm() {
            List<String> list = this.ims;
            if (list != null) {
                return list.get(0);
            }
            return null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            Stringify(this.emails, Utils.TAG_LABEL_EMAIL, sb);
            Stringify(this.phones, "tel:", sb);
            Stringify(this.ims, Utils.TAG_LABEL_TINODE, sb);
            return sb.toString();
        }

        public String bestContact() {
            if (this.ims != null) {
                return Utils.TAG_LABEL_TINODE + this.ims.get(0);
            } else if (this.phones != null) {
                return "tel:" + this.phones.get(0);
            } else if (this.emails == null) {
                return "";
            } else {
                return Utils.TAG_LABEL_EMAIL + this.emails.get(0);
            }
        }
    }
}
