package com.ss.android.socialbase.appdownloader;

import com.bytedance.sdk.openadsdk.adhost.R;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: R.java */
/* loaded from: classes.dex */
public final class a {

    /* compiled from: R.java */
    /* renamed from: com.ss.android.socialbase.appdownloader.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0138a {
        public static int appdownloader_detail_download_blue = R.color.appdownloader_detail_download_blue;
        public static int appdownloader_detail_download_blue_pressed = R.color.appdownloader_detail_download_blue_pressed;
        public static int appdownloader_detail_download_divider = R.color.appdownloader_detail_download_divider;
        public static int appdownloader_detail_download_gray = R.color.appdownloader_detail_download_gray;
        public static int appdownloader_detail_download_white = R.color.appdownloader_detail_download_white;
        public static int appdownloader_detail_download_white_pressed = R.color.appdownloader_detail_download_white_pressed;
        public static int appdownloader_notification_material_background_color = R.color.appdownloader_notification_material_background_color;
        public static int appdownloader_notification_title_color = R.color.appdownloader_notification_title_color;
        public static int appdownloader_s1 = R.color.appdownloader_s1;
        public static int appdownloader_s13 = R.color.appdownloader_s13;
        public static int appdownloader_s18 = R.color.appdownloader_s18;
        public static int appdownloader_s4 = R.color.appdownloader_s4;
        public static int appdownloader_s8 = R.color.appdownloader_s8;

        /* renamed from: ٌٌٌٌٌُُِِِِِِّْْٕٖٟٟٕٕٕٙٝٞٛٔٞٛٓٚٚٛٙٞٛٗ٘٘  reason: not valid java name and contains not printable characters */
        private static String m4884(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1698));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46336));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23175));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍُُُُِّّْْْٜٖٜٕٜٜٖٟٖٝٓٓٚٗٙٗٞٓٔٗٝٓٙٞٗٞ  reason: not valid java name and contains not printable characters */
        private static int m4885(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 171697522;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class b {
        public static int appdownloader_action_bg = R.drawable.appdownloader_action_bg;
        public static int appdownloader_ad_detail_download_progress = R.drawable.appdownloader_ad_detail_download_progress;
        public static int appdownloader_detail_download_progress_bar_horizontal = R.drawable.appdownloader_detail_download_progress_bar_horizontal;
        public static int appdownloader_detail_download_success_bg = R.drawable.appdownloader_detail_download_success_bg;
        public static int appdownloader_download_progress_bar_horizontal = R.drawable.appdownloader_download_progress_bar_horizontal;
        public static int appdownloader_download_progress_bar_horizontal_night = R.drawable.appdownloader_download_progress_bar_horizontal_night;

        /* renamed from: ًًًًًٌٌٌٌٌٍٍُُٟٖٕٖٕٜٖٜٖٗٞٛٛٗ٘ٓ٘ٓٝٓ٘ٔٝ٘ٚٚ  reason: not valid java name and contains not printable characters */
        private static String m4886(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 387));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52261));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44375));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍََُُُِِِِّْٜٟٟٜٖٟٕٟٟٛٞ٘ٞٝٔٗٓٓٔٔٛٚٓٗ  reason: not valid java name and contains not printable characters */
        private static int m4887(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1474540492);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class c {
        public static int appdownloader_action = R.id.appdownloader_action;
        public static int appdownloader_desc = R.id.appdownloader_desc;
        public static int appdownloader_download_progress = R.id.appdownloader_download_progress;
        public static int appdownloader_download_size = R.id.appdownloader_download_size;
        public static int appdownloader_download_status = R.id.appdownloader_download_status;
        public static int appdownloader_download_success = R.id.appdownloader_download_success;
        public static int appdownloader_download_success_size = R.id.appdownloader_download_success_size;
        public static int appdownloader_download_success_status = R.id.appdownloader_download_success_status;
        public static int appdownloader_download_text = R.id.appdownloader_download_text;
        public static int appdownloader_icon = R.id.appdownloader_icon;
        public static int appdownloader_root = R.id.appdownloader_root;

        /* renamed from: ًًٌٍَََََُُُُُِِِّّّْٜٟٖٖٜٟٕٕٖٔٝٝٙٞٚٞ٘ٗٝ  reason: not valid java name and contains not printable characters */
        private static int m4888(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-430830259);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍََُُُّْْْٟٟٟٖٕٚٚٚٗٙٛٙٚٞٚٛٛٞٚٚٚٞٚٗ  reason: not valid java name and contains not printable characters */
        private static String m4889(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62251));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42697));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10404));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class d {
        public static int appdownloader_notification_layout = R.layout.appdownloader_notification_layout;

        /* renamed from: ًًٌٍٍٍَََُِّّْْْٟٕٜٖٕٕٗٞٚ٘ٗٗٞٚٔٚٗٔٓٛٗٓٔٚ  reason: not valid java name and contains not printable characters */
        private static int m4890(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 402758380;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَََُِِِّْٟٕٖٟٕٕٕٟٜٟٝ٘ٝٝٔٚٝٗ٘ٓ٘ٓٙٝٛٚٝٗ  reason: not valid java name and contains not printable characters */
        private static String m4891(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39200));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 6019));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48910));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class e {
        public static int appdownloader_button_cancel_download = R.string.appdownloader_button_cancel_download;
        public static int appdownloader_button_queue_for_wifi = R.string.appdownloader_button_queue_for_wifi;
        public static int appdownloader_button_start_now = R.string.appdownloader_button_start_now;
        public static int appdownloader_download_percent = R.string.appdownloader_download_percent;
        public static int appdownloader_download_remaining = R.string.appdownloader_download_remaining;
        public static int appdownloader_download_unknown_title = R.string.appdownloader_download_unknown_title;
        public static int appdownloader_duration_hours = R.string.appdownloader_duration_hours;
        public static int appdownloader_duration_minutes = R.string.appdownloader_duration_minutes;
        public static int appdownloader_duration_seconds = R.string.appdownloader_duration_seconds;
        public static int appdownloader_label_cancel = R.string.appdownloader_label_cancel;
        public static int appdownloader_label_ok = R.string.appdownloader_label_ok;
        public static int appdownloader_notification_download = R.string.appdownloader_notification_download;
        public static int appdownloader_notification_download_complete_open = R.string.appdownloader_notification_download_complete_open;
        public static int appdownloader_notification_download_complete_with_install = R.string.appdownloader_notification_download_complete_with_install;
        public static int appdownloader_notification_download_complete_without_install = R.string.appdownloader_notification_download_complete_without_install;
        public static int appdownloader_notification_download_delete = R.string.appdownloader_notification_download_delete;
        public static int appdownloader_notification_download_failed = R.string.appdownloader_notification_download_failed;
        public static int appdownloader_notification_download_install = R.string.appdownloader_notification_download_install;
        public static int appdownloader_notification_download_open = R.string.appdownloader_notification_download_open;
        public static int appdownloader_notification_download_pause = R.string.appdownloader_notification_download_pause;
        public static int appdownloader_notification_download_restart = R.string.appdownloader_notification_download_restart;
        public static int appdownloader_notification_download_resume = R.string.appdownloader_notification_download_resume;
        public static int appdownloader_notification_download_space_failed = R.string.appdownloader_notification_download_space_failed;
        public static int appdownloader_notification_downloading = R.string.appdownloader_notification_downloading;
        public static int appdownloader_notification_need_wifi_for_size = R.string.appdownloader_notification_need_wifi_for_size;
        public static int appdownloader_notification_paused_in_background = R.string.appdownloader_notification_paused_in_background;
        public static int appdownloader_notification_prepare = R.string.appdownloader_notification_prepare;
        public static int appdownloader_notification_request_btn_no = R.string.appdownloader_notification_request_btn_no;
        public static int appdownloader_notification_request_btn_yes = R.string.appdownloader_notification_request_btn_yes;
        public static int appdownloader_notification_request_message = R.string.appdownloader_notification_request_message;
        public static int appdownloader_notification_request_title = R.string.appdownloader_notification_request_title;
        public static int appdownloader_tip = R.string.appdownloader_tip;
        public static int appdownloader_wifi_recommended_body = R.string.appdownloader_wifi_recommended_body;
        public static int appdownloader_wifi_recommended_title = R.string.appdownloader_wifi_recommended_title;
        public static int appdownloader_wifi_required_body = R.string.appdownloader_wifi_required_body;
        public static int appdownloader_wifi_required_title = R.string.appdownloader_wifi_required_title;

        /* renamed from: ٌٌٌٍٍٍٍَََُِْْٕٟٜٖٕٟٕٜٗ٘ٞٛٚٙٚ٘٘ٓٚٚٚٚٓٓٙ٘  reason: not valid java name and contains not printable characters */
        private static String m4892(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27686));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13570));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5845));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍٍِِِّّّْْْْٜٟٖٖٖٖٖٜٕٙٚ٘ٓٗٞٙٝ٘ٔٔٔ٘٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m4893(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-684310122);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class f {
        public static int appdownloader_style_detail_download_progress_bar = R.style.appdownloader_style_detail_download_progress_bar;
        public static int appdownloader_style_notification_text = R.style.appdownloader_style_notification_text;
        public static int appdownloader_style_notification_title = R.style.appdownloader_style_notification_title;
        public static int appdownloader_style_progress_bar = R.style.appdownloader_style_progress_bar;

        /* renamed from: ًٍٍٍََُُُِِِّْٕٟٟٜٕٟٟٖٟٛٝٓٝٔٛ٘ٚٓٝٙٙٗٙٚٛٗ  reason: not valid java name and contains not printable characters */
        private static String m4894(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24003));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48580));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38966));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍَُّّّّْْْٖٕٕٟٜٖٜ٘ٔٛٞ٘ٛٙ٘ٛٝٙٓٔٓ٘ٙٞٗ  reason: not valid java name and contains not printable characters */
        private static int m4895(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2119295574);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* renamed from: ًٌٌٌََُُِِّّْْْْْٖٜٜٞٔٝٛٞٗٞٝٙٛٚٓٗٝٝٔٗٝٝٞ  reason: not valid java name and contains not printable characters */
    private static int m4882(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1896068398;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍَُُُُِّّّْْْٜٟٕٟٜٟٖٜٕٖٞٓٔٓٙٚٝٞٔٞٓ٘ٙٔٓ  reason: not valid java name and contains not printable characters */
    private static String m4883(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14018));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29065));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31695));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
