package com.yanzhenjie.permission;

import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* compiled from: R.java */
/* loaded from: classes.dex */
public final class f {

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static final int alpha = 2130968615;
        public static final int coordinatorLayoutStyle = 2130968746;
        public static final int font = 2130968801;
        public static final int fontProviderAuthority = 2130968803;
        public static final int fontProviderCerts = 2130968804;
        public static final int fontProviderFetchStrategy = 2130968805;
        public static final int fontProviderFetchTimeout = 2130968806;
        public static final int fontProviderPackage = 2130968807;
        public static final int fontProviderQuery = 2130968808;
        public static final int fontStyle = 2130968809;
        public static final int fontVariationSettings = 2130968810;
        public static final int fontWeight = 2130968811;
        public static final int keylines = 2130968861;
        public static final int layout_anchor = 2130968866;
        public static final int layout_anchorGravity = 2130968867;
        public static final int layout_behavior = 2130968868;
        public static final int layout_dodgeInsetEdges = 2130968912;
        public static final int layout_insetEdge = 2130968921;
        public static final int layout_keyline = 2130968922;
        public static final int statusBarBackground = 2130969053;
        public static final int ttcIndex = 2130969151;

        private a() {
        }

        /* renamed from: ٌٍٍَُُُُِِّّّْْْٕٖٕٜٖٖٟٙٗٔٗٞٝ٘ٓٗٚ٘ٞٝٔٙ٘٘  reason: not valid java name and contains not printable characters */
        private static String m5396(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64295));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53086));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57016));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍَََُُُِِِّْْْٜٟٟٟٕٝٙٝٓٗٙٗٗٛٗٓٝٚ٘ٙٓ  reason: not valid java name and contains not printable characters */
        private static int m5397(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-210266869);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class b {
        public static final int notification_action_color_filter = 2131100015;
        public static final int notification_icon_bg_color = 2131100016;
        public static final int ripple_material_light = 2131100064;
        public static final int secondary_text_default_material_light = 2131100073;

        private b() {
        }

        /* renamed from: ًًٌَِِِْٟٜٜٟٖٜٜٕٝ٘ٝٞٞ٘ٚٙٞٔٓٓٙٛٛٙ٘ٔٗٝ٘ٓٔٛ  reason: not valid java name and contains not printable characters */
        private static int m5398(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1656508995);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍََُُّّّّّْْٟٜٟٟٕٕٞٓٔ٘ٞٙٙٙٔٙٓٙٗٗ٘ٓٔٝ  reason: not valid java name and contains not printable characters */
        private static String m5399(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44726));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62712));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64618));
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
    public static final class c {
        public static final int compat_button_inset_horizontal_material = 2131165283;
        public static final int compat_button_inset_vertical_material = 2131165284;
        public static final int compat_button_padding_horizontal_material = 2131165285;
        public static final int compat_button_padding_vertical_material = 2131165286;
        public static final int compat_control_corner_material = 2131165287;
        public static final int compat_notification_large_icon_max_height = 2131165288;
        public static final int compat_notification_large_icon_max_width = 2131165289;
        public static final int notification_action_icon_size = 2131165417;
        public static final int notification_action_text_size = 2131165418;
        public static final int notification_big_circle_margin = 2131165419;
        public static final int notification_content_margin_start = 2131165420;
        public static final int notification_large_icon_height = 2131165421;
        public static final int notification_large_icon_width = 2131165422;
        public static final int notification_main_column_padding_top = 2131165423;
        public static final int notification_media_narrow_margin = 2131165424;
        public static final int notification_right_icon_size = 2131165425;
        public static final int notification_right_side_padding_top = 2131165426;
        public static final int notification_small_icon_background_padding = 2131165427;
        public static final int notification_small_icon_size_as_large = 2131165428;
        public static final int notification_subtext_size = 2131165429;
        public static final int notification_top_pad = 2131165430;
        public static final int notification_top_pad_large_text = 2131165431;

        private c() {
        }

        /* renamed from: ًٌٌٌٌٍََُّّّْْٜٟٖٟٟٖٕٕٟٛٚٗٔٞٔٚٛٓٓٞٚٞٛٗٞ٘  reason: not valid java name and contains not printable characters */
        private static int m5400(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1810058201;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍََُْْٕٟٟٟٟٟٖٜٜٜٝٓٗٝٙٗٗٞٓٚٛٓٚٓٗ٘٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m5401(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5844));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53892));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40263));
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
        public static final int notification_action_background = 2131231631;
        public static final int notification_bg = 2131231632;
        public static final int notification_bg_low = 2131231633;
        public static final int notification_bg_low_normal = 2131231634;
        public static final int notification_bg_low_pressed = 2131231635;
        public static final int notification_bg_normal = 2131231636;
        public static final int notification_bg_normal_pressed = 2131231637;
        public static final int notification_icon_background = 2131231638;
        public static final int notification_template_icon_bg = 2131231639;
        public static final int notification_template_icon_low_bg = 2131231640;
        public static final int notification_tile_bg = 2131231641;
        public static final int notify_panel_notification_icon_bg = 2131231642;

        private d() {
        }

        /* renamed from: ًًٌٍَُِِِِْْٟٖٕٖٟٕٜٟٜٜٙٓٛٓٞٓٙٚ٘٘ٗ٘ٔٞٙٛٝٝ  reason: not valid java name and contains not printable characters */
        private static String m5402(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31054));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30916));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18463));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍٍَُِّْْْْْْْٕٟٜٛٞٞٓٚ٘ٛ٘ٚٓٛٙٝٓٗٙٔٓ  reason: not valid java name and contains not printable characters */
        private static int m5403(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-17112467);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class e {
        public static final int action_container = 2131296281;
        public static final int action_divider = 2131296283;
        public static final int action_image = 2131296284;
        public static final int action_text = 2131296290;
        public static final int actions = 2131296291;
        public static final int async = 2131296386;
        public static final int blocking = 2131296396;
        public static final int bottom = 2131296397;
        public static final int chronometer = 2131296476;
        public static final int end = 2131296552;
        public static final int forever = 2131296597;
        public static final int icon = 2131296656;
        public static final int icon_group = 2131296657;
        public static final int info = 2131296672;
        public static final int italic = 2131296677;
        public static final int left = 2131296808;
        public static final int line1 = 2131296810;
        public static final int line3 = 2131296811;
        public static final int none = 2131296952;
        public static final int normal = 2131296953;
        public static final int notification_background = 2131296954;
        public static final int notification_main_column = 2131296955;
        public static final int notification_main_column_container = 2131296956;
        public static final int right = 2131297057;
        public static final int right_icon = 2131297058;
        public static final int right_side = 2131297059;
        public static final int start = 2131297139;
        public static final int tag_transition_group = 2131297179;
        public static final int tag_unhandled_key_event_manager = 2131297180;
        public static final int tag_unhandled_key_listeners = 2131297181;
        public static final int text = 2131297182;
        public static final int text2 = 2131297183;
        public static final int time = 2131297195;
        public static final int title = 2131297203;
        public static final int top = 2131297217;

        private e() {
        }

        /* renamed from: ًٌٍٍٍِِِّّٜٖٟٜٜٖٖٕٕٙٚٝٞٗٞٓٙٞٗٗٓٗٔٔٛٞٗٞٓٚ  reason: not valid java name and contains not printable characters */
        private static int m5404(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1120563446;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٍَُُُُْْٟٖٟٖٕٟٖٟٟٚٞٛٝٞٙٞ٘ٓٗٔٙٔٗٞٚٝٚ  reason: not valid java name and contains not printable characters */
        private static String m5405(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38327));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32104));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6082));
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
    /* renamed from: com.yanzhenjie.permission.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0154f {
        public static final int status_bar_notification_info_maxnum = 2131361807;

        private C0154f() {
        }

        /* renamed from: ًٌٍٍَََُُّّّّّّْْٖٕٜٟٜٜٕٕٓٞٚٛٞٓٙٛٞٗٞٓٝٛٙ  reason: not valid java name and contains not printable characters */
        private static String m5406(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52029));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23332));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38686));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍََِِِّْْْٖٖٜٕٜٜٖٟٖٝ٘ٞٚ٘ٝٔٙ٘ٚٚٙٓٗ٘٘ٙٓٛ  reason: not valid java name and contains not printable characters */
        private static int m5407(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1071816947);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class g {
        public static final int notification_action = 2131493097;
        public static final int notification_action_tombstone = 2131493098;
        public static final int notification_template_custom_big = 2131493107;
        public static final int notification_template_icon_group = 2131493108;
        public static final int notification_template_part_chronometer = 2131493112;
        public static final int notification_template_part_time = 2131493113;

        private g() {
        }

        /* renamed from: ًٌٍََََُُُُِِِّّّٖٖٜٖٟٜٙٓٙٙٗٓٙٞ٘ٙٓٚٙٓٗ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m5408(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16354));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39648));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8954));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍَََُُِِِِْٜٖٕٟٖٓ٘ٛٞٗٙٚٚٓٝٞٝٓٝٚٓٓٚٝٛٝ  reason: not valid java name and contains not printable characters */
        private static int m5409(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1536207445;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class h {
        public static final int permission_name_accounts = 2131689996;
        public static final int permission_name_calendar = 2131689997;
        public static final int permission_name_camera = 2131689998;
        public static final int permission_name_contacts = 2131689999;
        public static final int permission_name_location = 2131690000;
        public static final int permission_name_microphone = 2131690001;
        public static final int permission_name_phone = 2131690002;
        public static final int permission_name_sensors = 2131690004;
        public static final int permission_name_sms = 2131690005;
        public static final int permission_name_storage = 2131690006;
        public static final int status_bar_notification_info_overflow = 2131690133;

        private h() {
        }

        /* renamed from: ًًًٌٌٍٍَََِِّّْٖٟٖٜٟٖٓٝٙٔٓٗٔٗ٘ٞٛٙٓٚٓٙٓٚٙ  reason: not valid java name and contains not printable characters */
        private static String m5410(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42307));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64761));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 559));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌُُِّْْْٜٖٟٟٕٖٕٖٜٛٛٔٔٚٗٙٙٗٓ٘ٝ٘ٗٙٝٔٚٔٓٛ  reason: not valid java name and contains not printable characters */
        private static int m5411(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-332232943);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class i {
        public static final int Permission = 2131755237;
        public static final int Permission_Theme = 2131755238;
        public static final int TextAppearance_Compat_Notification = 2131755330;
        public static final int TextAppearance_Compat_Notification_Info = 2131755331;
        public static final int TextAppearance_Compat_Notification_Line2 = 2131755333;
        public static final int TextAppearance_Compat_Notification_Time = 2131755336;
        public static final int TextAppearance_Compat_Notification_Title = 2131755338;
        public static final int Widget_Compat_NotificationActionContainer = 2131755513;
        public static final int Widget_Compat_NotificationActionText = 2131755514;
        public static final int Widget_Support_CoordinatorLayout = 2131755561;

        private i() {
        }

        /* renamed from: ًًًًٌٌٍَُُِّْْْٟٕٖٜٜٜٔٛٞٓ٘ٙٛٚ٘ٙٚٚٗٗٞٝٔٗٚ  reason: not valid java name and contains not printable characters */
        private static String m5412(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2213));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44453));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14039));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍَُِّّْٕٖٜٜٕٟٕٜٜٕٞٓٗ٘٘ٙٚٙٚ٘ٓٝٞٗٓٝٓٚٞ  reason: not valid java name and contains not printable characters */
        private static int m5413(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 785458717;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class j {
        public static final int ColorStateListItem_alpha = 2;
        public static final int ColorStateListItem_android_alpha = 1;
        public static final int ColorStateListItem_android_color = 0;
        public static final int CoordinatorLayout_Layout_android_layout_gravity = 0;
        public static final int CoordinatorLayout_Layout_layout_anchor = 1;
        public static final int CoordinatorLayout_Layout_layout_anchorGravity = 2;
        public static final int CoordinatorLayout_Layout_layout_behavior = 3;
        public static final int CoordinatorLayout_Layout_layout_dodgeInsetEdges = 4;
        public static final int CoordinatorLayout_Layout_layout_insetEdge = 5;
        public static final int CoordinatorLayout_Layout_layout_keyline = 6;
        public static final int CoordinatorLayout_keylines = 0;
        public static final int CoordinatorLayout_statusBarBackground = 1;
        public static final int FontFamilyFont_android_font = 0;
        public static final int FontFamilyFont_android_fontStyle = 2;
        public static final int FontFamilyFont_android_fontVariationSettings = 4;
        public static final int FontFamilyFont_android_fontWeight = 1;
        public static final int FontFamilyFont_android_ttcIndex = 3;
        public static final int FontFamilyFont_font = 5;
        public static final int FontFamilyFont_fontStyle = 6;
        public static final int FontFamilyFont_fontVariationSettings = 7;
        public static final int FontFamilyFont_fontWeight = 8;
        public static final int FontFamilyFont_ttcIndex = 9;
        public static final int FontFamily_fontProviderAuthority = 0;
        public static final int FontFamily_fontProviderCerts = 1;
        public static final int FontFamily_fontProviderFetchStrategy = 2;
        public static final int FontFamily_fontProviderFetchTimeout = 3;
        public static final int FontFamily_fontProviderPackage = 4;
        public static final int FontFamily_fontProviderQuery = 5;
        public static final int GradientColorItem_android_color = 0;
        public static final int GradientColorItem_android_offset = 1;
        public static final int GradientColor_android_centerColor = 7;
        public static final int GradientColor_android_centerX = 3;
        public static final int GradientColor_android_centerY = 4;
        public static final int GradientColor_android_endColor = 1;
        public static final int GradientColor_android_endX = 10;
        public static final int GradientColor_android_endY = 11;
        public static final int GradientColor_android_gradientRadius = 5;
        public static final int GradientColor_android_startColor = 0;
        public static final int GradientColor_android_startX = 8;
        public static final int GradientColor_android_startY = 9;
        public static final int GradientColor_android_tileMode = 6;
        public static final int GradientColor_android_type = 2;
        public static final int[] ColorStateListItem = {16843173, 16843551, R.attr.alpha};
        public static final int[] CoordinatorLayout = {R.attr.keylines, R.attr.statusBarBackground};
        public static final int[] CoordinatorLayout_Layout = {16842931, R.attr.layout_anchor, R.attr.layout_anchorGravity, R.attr.layout_behavior, R.attr.layout_dodgeInsetEdges, R.attr.layout_insetEdge, R.attr.layout_keyline};
        public static final int[] FontFamily = {R.attr.fontProviderAuthority, R.attr.fontProviderCerts, R.attr.fontProviderFetchStrategy, R.attr.fontProviderFetchTimeout, R.attr.fontProviderPackage, R.attr.fontProviderQuery};
        public static final int[] FontFamilyFont = {16844082, 16844083, 16844095, 16844143, 16844144, R.attr.font, R.attr.fontStyle, R.attr.fontVariationSettings, R.attr.fontWeight, R.attr.ttcIndex};
        public static final int[] GradientColor = {16843165, 16843166, 16843169, 16843170, 16843171, 16843172, 16843265, 16843275, 16844048, 16844049, 16844050, 16844051};
        public static final int[] GradientColorItem = {16843173, 16844052};

        private j() {
        }

        /* renamed from: ًًٌٌٌٍََََِّّْٕٜٖٖٕٜٟٞٛٝٛٝٔٗٝٔٛٛٓٝٓٗٛٙٔ٘  reason: not valid java name and contains not printable characters */
        private static String m5414(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12460));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53195));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5785));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍََِّّْٟٟٕٕٖٜٖٕٗٚٚٙٗ٘ٙ٘ٛٛٝٛٞٔٓٞٙٚ٘  reason: not valid java name and contains not printable characters */
        private static int m5415(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-22561330);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: R.java */
    /* loaded from: classes.dex */
    public static final class k {
        public static final int permission_file_paths = 2131886083;

        private k() {
        }

        /* renamed from: ًًٌٍَََُِّّّّّْْْٜٖٕٖٜٕٓ٘ٔٛٛٙٛٙٗٝٝٛٙٓٚٞٞ  reason: not valid java name and contains not printable characters */
        private static String m5416(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 48988));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10081));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10112));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍَُُِّْْٟٜٕٟٟٕٖٖٕٕٕٛٓٓٝٙٚٓٚٔٙٝٞٚٙ٘ٛٚ٘  reason: not valid java name and contains not printable characters */
        private static int m5417(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1402334878);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    private f() {
    }

    /* renamed from: ًًٌٍَََُُِّّْْٖٜٕٕٜٞٓٛٛٙٔٗٔٓٓٙٙٔٛٓٚٓٗٞٚٚ  reason: not valid java name and contains not printable characters */
    private static int m5394(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-133456268);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍَُُِّّّّْٖٕٕٟٟٜٖٕٟٕٛ٘ٓٓٗٔٗٛٚٚٙٗٝٔٔٞٗٔ  reason: not valid java name and contains not printable characters */
    private static String m5395(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22047));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54683));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13249));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
