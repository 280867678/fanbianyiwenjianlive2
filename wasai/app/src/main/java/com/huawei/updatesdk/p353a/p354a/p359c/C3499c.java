package com.huawei.updatesdk.p353a.p354a.p359c;

import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.updatesdk.a.a.c.c */
/* loaded from: classes.dex */
public class C3499c {

    /* renamed from: a */
    private static final Map<String, String> f16444a = new HashMap();

    static {
        f16444a.put("android.hardware.audio.output", "1");
        f16444a.put("android.hardware.bluetooth", "2");
        f16444a.put("android.hardware.bluetooth_le", "3");
        f16444a.put("android.hardware.camera", "4");
        f16444a.put("android.hardware.camera.any", "5");
        f16444a.put("android.hardware.camera.autofocus", Constants.VIA_SHARE_TYPE_INFO);
        f16444a.put("android.hardware.camera.capability.manual_post_processing", "7");
        f16444a.put("android.hardware.camera.flash", Constants.VIA_SHARE_TYPE_PUBLISHVIDEO);
        f16444a.put("android.hardware.camera.front", "9");
        f16444a.put("android.hardware.consumerir", "A");
        f16444a.put("android.hardware.faketouch", "B");
        f16444a.put("android.hardware.fingerprint", "C");
        f16444a.put("android.hardware.location", "D");
        f16444a.put("android.hardware.location.gps", "E");
        f16444a.put("android.hardware.location.network", "F");
        f16444a.put("android.hardware.microphone", "G");
        f16444a.put("android.hardware.nfc", "H");
        f16444a.put("android.hardware.nfc.any", "I");
        f16444a.put("android.hardware.nfc.hce", "J");
        f16444a.put("android.hardware.nfc.hcef", "K");
        f16444a.put("android.hardware.opengles.aep", "L");
        f16444a.put("android.hardware.ram.normal", "M");
        f16444a.put("android.hardware.screen.landscape", "N");
        f16444a.put("android.hardware.screen.portrait", "O");
        f16444a.put("android.hardware.sensor.accelerometer", "P");
        f16444a.put("android.hardware.sensor.barometer", "Q");
        f16444a.put("android.hardware.sensor.compass", "R");
        f16444a.put("android.hardware.sensor.gyroscope", "S");
        f16444a.put("android.hardware.sensor.light", "T");
        f16444a.put("android.hardware.sensor.proximity", "U");
        f16444a.put("android.hardware.sensor.stepcounter", "V");
        f16444a.put("android.hardware.sensor.stepdetector", "W");
        f16444a.put("android.hardware.telephony", "X");
        f16444a.put("android.hardware.telephony.gsm", "Y");
        f16444a.put("android.hardware.telephony.ims", "Z");
        f16444a.put("android.hardware.touchscreen", HmsInstanceId.f15345a);
        f16444a.put("android.hardware.touchscreen.multitouch", HmsInstanceIdEx.f15351a);
        f16444a.put("android.hardware.touchscreen.multitouch.distinct", "c");
        f16444a.put("android.hardware.touchscreen.multitouch.jazzhand", "d");
        f16444a.put("android.hardware.usb.accessory", "e");
        f16444a.put("android.hardware.usb.host", "f");
        f16444a.put("android.hardware.vulkan.compute", "g");
        f16444a.put("android.hardware.vulkan.level", "h");
        f16444a.put("android.hardware.vulkan.version", "i");
        f16444a.put("android.hardware.wifi", "j");
        f16444a.put("android.hardware.wifi.direct", "k");
        f16444a.put("android.hardware.wifi.passpoint", "l");
        f16444a.put("android.software.activities_on_secondary_displays", "m");
        f16444a.put("android.software.app_widgets", "n");
        f16444a.put("android.software.autofill", "o");
        f16444a.put("android.software.backup", "p");
        f16444a.put("android.software.cant_save_state", "q");
        f16444a.put("android.software.companion_device_setup", "r");
        f16444a.put("android.software.connectionservice", "s");
        f16444a.put("android.software.cts", "t");
        f16444a.put("android.software.device_admin", "u");
        f16444a.put("android.software.file_based_encryption", "v");
        f16444a.put("android.software.freeform_window_management", "w");
        f16444a.put("android.software.home_screen", "x");
        f16444a.put("android.software.input_methods", "y");
        f16444a.put("android.software.ipsec_tunnels", "z");
        f16444a.put("android.software.live_wallpaper", "00");
        f16444a.put("android.software.managed_users", "01");
        f16444a.put("android.software.midi", "02");
        f16444a.put("android.software.picture_in_picture", "03");
        f16444a.put("android.software.print", "04");
        f16444a.put("android.software.secure_lock_screen", "05");
        f16444a.put("android.software.securely_removes_users", "06");
        f16444a.put("android.software.verified_boot", "07");
        f16444a.put("android.software.voice_recognizers", "08");
        f16444a.put("android.software.webview", "09");
        f16444a.put("android.sofware.nfc.beam", "0A");
        f16444a.put("com.huawei.software.features.china", "0B");
        f16444a.put("com.huawei.software.features.full", "0C");
        f16444a.put("com.huawei.system.feature", "0D");
        f16444a.put("com.nxp.mifare", "0E");
        f16444a.put("huawei.android.hardware.stylus", "0F");
        f16444a.put("android.hardware.audio.low_latency", "0G");
        f16444a.put("android.hardware.camera.capability.raw", "0H");
        f16444a.put("android.hardware.camera.external", "0I");
        f16444a.put("android.hardware.telephony.cdma", "0J");
        f16444a.put("android.software.file_based_encryption", "0K");
        f16444a.put("android.software.sip", "0L");
        f16444a.put("android.software.sip.voip", "0M");
        f16444a.put("android.software.vr.mode", "0N");
        f16444a.put("cn.google.services", "0O");
        f16444a.put("com.google.android.feature.services_updater", "0P");
        f16444a.put("com.google.android.feature.ZERO_TOUCH", "0Q");
        f16444a.put("com.huawei.software.features.oversea", "0R");
    }

    /* renamed from: a */
    public static String m7709a(String str) {
        return f16444a.containsKey(str) ? f16444a.get(str) : str;
    }
}
