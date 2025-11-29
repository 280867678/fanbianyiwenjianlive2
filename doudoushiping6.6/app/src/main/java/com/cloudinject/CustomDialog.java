package com.cloudinject;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.Base64;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import cd.C22531;
import cd.DialogInterface$OnClickListenerC22532;
import java.lang.reflect.Field;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public class CustomDialog extends AsyncTask<String, Exception, C22531> implements DialogInterface.OnClickListener {

    /* renamed from: ̖̖̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private static SharedPreferences f69780;

    /* renamed from: ̖̖̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    private static boolean f69781;

    /* renamed from: ̖̙̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private static CustomDialog f69782 = new CustomDialog();

    /* renamed from: ̙̙̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    private static Activity f69783;

    static {
        Log.d(CryptoBox.decrypt("04E992D675EDF9EC7E250E6E7DF77D2D"), CryptoBox.decrypt("57829289BF1FBFA6"));
    }

    /* renamed from: ̖ */
    public static final void m57182(Activity activity, String str) {
        f69783 = activity;
        f69780 = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes(CryptoBox.decrypt("20CDEC9616F5F551")), 0), CryptoBox.decrypt("20CDEC9616F5F551"));
            if (str2.contains(CryptoBox.decrypt("10837335DF49FF2E"))) {
                str = str2;
            }
        } catch (Exception unused) {
        }
        try {
            if (str.startsWith(CryptoBox.decrypt("F8486CF03942DB54"))) {
                f69781 = true;
            } else {
                f69781 = false;
            }
            Class.forName(CryptoBox.decrypt("F955D6CD6E76262A89F98455D93D803224EA3AA4C86860A3"));
            new CustomDialog().execute(str.replace(CryptoBox.decrypt("39F00B359E53CD58"), CryptoBox.decrypt("0C0285679C042A08")));
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public C22531 doInBackground(String[] strArr) {
        Exception[] excArr;
        String str = strArr[0];
        if (str == null || str.trim().isEmpty() || !str.contains(CryptoBox.decrypt("10837335DF49FF2E"))) {
            excArr = new Exception[]{new Exception(m73464(CryptoBox.decrypt("F8E500899394BC15C39E97DD36D185BB8209DB9459674A9E995B2F99D586EE0DB4CA5B6226A0193CFE4600D00A347F36")) + str)};
        } else {
            try {
                String str2 = m73465(str);
                if (str2 == null || str2.trim().isEmpty()) {
                    publishProgress(new Exception(m73464(CryptoBox.decrypt("AA18E92FE6C9C63B53783CFE66143A34D951C8CAC5C7355B9CBE856D7C38007E58F88DB12C31EA2CC86553902098D74F0C0D1B848B80AA899CF73B8BBF597960FA5424A8408593AC"))));
                    return null;
                }
                try {
                    if (!str2.contains(m73464(CryptoBox.decrypt("A8B3935A5AF942C8E6B4307C0B594BCA2947B9CE575A82ABD1E43B3C432527EF767C08ABC0AE81840EBECEBB5DFE3E2D"))) || !str2.contains(m73464(CryptoBox.decrypt("EF838B88F2A702A80A86D59995602C52A2A8C9C170AE2715C77521FD2D147CB73936DA278957FF8C4BB4392C0F4735E8")))) {
                        throw new Exception(m73464(CryptoBox.decrypt("C1B8AAA9E6547633BCD86511A183DEFF3CC289133C7F18F27BF459213F4CFFDD90CCAD9F29E2096ADE0B377289F88C3CC83B32181C6212D0AF64C977A372B5A57CD7523D5B0CA06F")));
                    }
                    C22531 r3 = new C22531();
                    int lastIndexOf = str2.lastIndexOf(m73464(CryptoBox.decrypt("A8B3935A5AF942C8E6B4307C0B594BCA2947B9CE575A82ABD1E43B3C432527EF767C08ABC0AE81840EBECEBB5DFE3E2D")));
                    int lastIndexOf2 = str2.lastIndexOf(m73464(CryptoBox.decrypt("EF838B88F2A702A80A86D59995602C52A2A8C9C170AE2715C77521FD2D147CB73936DA278957FF8C4BB4392C0F4735E8")), lastIndexOf);
                    if (lastIndexOf2 != -1) {
                        C22531.f68358 = str2.substring(lastIndexOf2, lastIndexOf).replace("\\\"", "\"").replace(CryptoBox.decrypt("459CCFE90112EF82"), CryptoBox.decrypt("0F8070742BAEF54B")).replace(CryptoBox.decrypt("9B19D016FDE4BBED"), CryptoBox.decrypt("F1BFCB19FBDB7A22")).replace(CryptoBox.decrypt("8359582D4AB7F820"), CryptoBox.decrypt("524F746AD6886CFE")).replace("\\u003C", CryptoBox.decrypt("0F8070742BAEF54B")).replace(CryptoBox.decrypt("13198C6396C8906158979B69054A4B66"), CryptoBox.decrypt("25EBCF5688272C86")).replace(CryptoBox.decrypt("A0F7C515D42324A26874BC55D5CD463E"), CryptoBox.decrypt("524F746AD6886CFE")).replace(CryptoBox.decrypt("50A1CFACDA1251B7"), CryptoBox.decrypt("524F746AD6886CFE"));
                        r3.f68362 = m73466(m73464(CryptoBox.decrypt("EC1F49A0314D0E9DD68C27D826860A409926371BBA909BB38684F1B598CCC078")));
                        r3.f68372 = m73466(m73464(CryptoBox.decrypt("8F92F0DBBAF88C840CC684B2DCD097C944829ECB8ADE1E70B2A12FB78315C016")));
                        C22531.f68355 = m73466(m73464(CryptoBox.decrypt("33E33114B9B655918F3EC69B18692BC16BF074CA20D30F8DB9A0E311809CC499")));
                        String str3 = f69783.getPackageManager().getPackageInfo(f69783.getPackageName(), 0).versionName;
                        SharedPreferences sharedPreferences = f69780;
                        if (str3 == null || str3.isEmpty()) {
                            str3 = "";
                        }
                        C22531.f68360 = sharedPreferences.getString(CryptoBox.decrypt("E187CC0072B98B29C0CB5D87C9BD584F"), str3);
                        r3.f68366 = m73466(m73464(CryptoBox.decrypt("43802EED616B59D7467DA6000C92DFBEB8715DA5837A93F3871DEFA21A41BC1E")));
                        r3.f68375 = m73466(m73464(CryptoBox.decrypt("518DD1C0FC554C9D8C1DC73B157DD86961F0AC949AF7FE80F451A545A9835C0B696F6E66F2685405259A02D19DB7302D")));
                        r3.f68369 = m73466(m73464(CryptoBox.decrypt("FB0EA09AC009DA48B1402CC3F5DC830EE4E734AD29EACF310091FCF8F9AAC3BC")));
                        r3.f68377 = m73466(m73464(CryptoBox.decrypt("F92922821EA1755390FCC4DA5AFC7F83D0163D31BC77BC4AD6030517025F0797894F029CFA431180472344B3EA902A69")));
                        r3.f68363 = m73466(m73464(CryptoBox.decrypt("5FC68A6AE004A308EF0FBF2953899370B09BD93EC55B6B11B81924B0130D80CB")));
                        r3.f68379 = m73466(m73464(CryptoBox.decrypt("7BE95BB408B3958CA14EAA5277609E5954FF69021688CFEDCCF14BC9B890265A")));
                        r3.f68376 = m73466(m73464(CryptoBox.decrypt("B8911F8F36FC511385334B916F641581CE1742D6426AFD2B82BA13F196F889E3")));
                        r3.f68368 = m73466(m73464(CryptoBox.decrypt("BD4567619649E3D124654A74BEC7D9908022F141AFFF8DB9F2848701D5BFDD58")));
                        r3.f68373 = m73466(m73464(CryptoBox.decrypt("BC6D028349712F3BF0AF445D509EDA0B324BBA2453E1B245D8837A917D13BB49")));
                        r3.f68370 = m73466(m73464(CryptoBox.decrypt("F1DE69126717A6EEE21E9ADA7152F4AEA238A39C8A408FAFAE3201C4C30B106F40011DF1951EBE82FE2FD26937486A02")));
                        r3.f68378 = m73466(m73464(CryptoBox.decrypt("C8389913B1E4DBACEEFFD7E8BF7AD76328636DDE20DBCBC53AEED7C59A8A8B0675CDAE9D8731EB227D8F6665213DCE2E")));
                        C22531.f68359 = m73466(m73464(CryptoBox.decrypt("5195E33061977D89A1F313133689C329ECE63D4FAAEB8AA59345415B90BCF11FD3EE5347B92B1DA7F3E132BD5F76712F")));
                        r3.f68374 = m73466(m73464(CryptoBox.decrypt("8BA0D9F6812FE6D74A1099F4CCACC5CD8621D81E0B126854029129EEF8D033EF")));
                        r3.f68371 = m73466(m73464(CryptoBox.decrypt("80E3D49FE5BBB38AD0FB4A6918411F6DF061A24A776B56F9F829B92C968329EB7320E0A77213F0567C2BC835DF80FD23")));
                        r3.f68367 = m73466(m73464(CryptoBox.decrypt("1285CE19CF6FAC8C8DE3CC9439DC697E2E85D14146BA0C56CD87BDB2660B3BE36A09C9ECC1B02A6378CDBAE80EB0237C")));
                        C22531.f68357 = m73466(m73464(CryptoBox.decrypt("A9EFCF079CC4DF698A633C3A4DF7ADD6F9182A7B8779C6E77607AB8A168F55753ED94469194C9EE3236D0A4B8D9FDA6B")));
                        r3.f68361 = m73466(m73464(CryptoBox.decrypt("7ABC62546B425F89F1DB79702F6CF49C2027E46CDA68BD5BDF9AB294074564C3")));
                        r3.f68365 = m73466(m73464(CryptoBox.decrypt("B887D727DF6DEC5FF898219AFFE07224102E7D466DEA5D0CDDE5A1B755FE8B0D4F82ABB5B767A43C3A580B0977C87EAA")));
                        r3.f68364 = m73466(m73464(CryptoBox.decrypt("C3EB647C245F3CE34ED9A7F1A8EA29F4BA5D9D6A589F9C4191308AC2DACBC3E85E1B613CAB455F8CE7D78EE824B6615A")));
                        C22531.f68356 = m73466(m73464(CryptoBox.decrypt("D046F899EB3F13F0220673272AD8A8869FFEF023923DF6F8638F1801643D17F20A29565DDA908C8935FA51553BDD1901")));
                        return r3;
                    }
                    throw new Exception(CryptoBox.decrypt("CB7F341DA6C1022620DE491823774AF1DC2454B41538417B"));
                } catch (Exception e) {
                    excArr = new Exception[]{e};
                }
            } catch (Exception e2) {
                excArr = new Exception[]{e2};
            }
        }
        publishProgress(excArr);
        return null;
    }

    /* renamed from: ̗ */
    public static final void m57181(Activity activity, String str) {
        f69783 = activity;
        f69780 = PreferenceManager.getDefaultSharedPreferences(activity);
        try {
            String str2 = new String(Base64.decode(str.getBytes(CryptoBox.decrypt("20CDEC9616F5F551")), 0), CryptoBox.decrypt("20CDEC9616F5F551"));
            if (str2.contains(CryptoBox.decrypt("10837335DF49FF2E"))) {
                str = str2;
            }
        } catch (Exception unused) {
        }
        try {
            if (str.startsWith(CryptoBox.decrypt("F8486CF03942DB54"))) {
                f69781 = true;
            } else {
                f69781 = false;
            }
            Class.forName(CryptoBox.decrypt("F955D6CD6E76262A89F98455D93D803224EA3AA4C86860A3"));
            f69782.execute(str.replace(CryptoBox.decrypt("39F00B359E53CD58"), CryptoBox.decrypt("0C0285679C042A08")));
        } catch (Exception unused2) {
        }
    }

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    private static String m73464(String str) {
        byte[] bArr;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance(CryptoBox.decrypt("C627E8B51BC17CB3FB68BB0695BF13B98184EEC3155053E2")).generateSecret(new PBEKeySpec(CryptoBox.decrypt("0CB4D09FEB2B6050").toCharArray(), CryptoBox.decrypt("F9C392D2E8760C045A20C29C283AB2EA").getBytes(CryptoBox.decrypt("20CDEC9616F5F551")), 5, 256)).getEncoded(), CryptoBox.decrypt("C31C0600CE3E9978"));
            Cipher cipher = Cipher.getInstance(CryptoBox.decrypt("4B7BCC4C8AEA20ABA3EEC56AB93970B8761BA3E3D20EC1D9"));
            cipher.init(2, secretKeySpec, new IvParameterSpec(CryptoBox.decrypt("441CF97B6103E7EF9BA0AFF84BD19B910EA7CA9F1494BB61").getBytes(CryptoBox.decrypt("20CDEC9616F5F551"))));
            bArr = cipher.doFinal(Base64.decode(str, 0));
        } catch (Exception unused) {
            bArr = null;
        }
        return bArr != null ? new String(bArr) : str;
    }

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    private static String m73465(String str) {
        return str;
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    private final String m73466(String str) {
        if (str != null) {
            try {
                if (!str.trim().isEmpty()) {
                    String str2 = CryptoBox.decrypt("137A16D0AA2DD7EE") + str + CryptoBox.decrypt("E329259EB99343E7");
                    String str3 = CryptoBox.decrypt("04F80E7AEC79A22B") + str + CryptoBox.decrypt("E329259EB99343E7");
                    String str4 = C22531.f68358;
                    return str4.substring(str2.length() + str4.indexOf(str2), C22531.f68358.indexOf(str3));
                }
            } catch (Exception e) {
                publishProgress(e);
            }
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0081, code lost:
        if ((r6 instanceof android.content.ActivityNotFoundException) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0083, code lost:
        r6 = android.widget.Toast.makeText(com.cloudinject.CustomDialog.f69783, m73464(rxc.internal.operators.CryptoBox.decrypt("CC38E38E25CEAD0CC1E1FAACE677AE624BB95F42CF37F653EF7FD8B9CC5E8A8803F8306571ADE336B9B21D9B7E580BB6")), 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0094, code lost:
        r6 = android.widget.Toast.makeText(com.cloudinject.CustomDialog.f69783, r6.toString(), 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009e, code lost:
        r6.show();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x012b, code lost:
        if ((r6 instanceof android.content.ActivityNotFoundException) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x01b5, code lost:
        if ((r6 instanceof android.content.ActivityNotFoundException) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01b9, code lost:
        return;
     */
    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m73468(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cloudinject.CustomDialog.m73468(java.lang.String):void");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String trim = C22531.f68359.trim();
        String trim2 = C22531.f68357.trim();
        String trim3 = C22531.f68356.trim();
        try {
            switch (i) {
                case -3:
                    if (trim3.startsWith(m73464(CryptoBox.decrypt("FE0161083793D8CAA1C925533227F7B26E3EC9FBEC5B3848C5132144F4CB5420")))) {
                        Field declaredField = dialogInterface.getClass().getSuperclass().getDeclaredField(CryptoBox.decrypt("190567F62F3A2684C9FC4CA8CF90DC11"));
                        declaredField.setAccessible(true);
                        declaredField.set(dialogInterface, Boolean.TRUE);
                        return;
                    } else if (trim3.startsWith(m73464(CryptoBox.decrypt("6352198648D6644D8CEE503AC5102735D89C5146153C05C307E94C287C7D7F39")))) {
                        f69783.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } else if (trim3.startsWith(m73464(CryptoBox.decrypt("C749D033AFE42204C50F7DDCD8F0565800DB62E255463F18CD1C0D0504AD5A87")))) {
                        if (trim3.contains(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                            Toast.makeText(f69783, trim3.substring(trim3.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))) + 2), 1).show();
                        }
                        f69780.edit().putString(CryptoBox.decrypt("E187CC0072B98B29C0CB5D87C9BD584F"), C22531.f68355).apply();
                        Field declaredField2 = dialogInterface.getClass().getSuperclass().getDeclaredField(CryptoBox.decrypt("190567F62F3A2684C9FC4CA8CF90DC11"));
                        declaredField2.setAccessible(true);
                        declaredField2.set(dialogInterface, Boolean.TRUE);
                        return;
                    } else if (trim3.startsWith(m73464(CryptoBox.decrypt("EACF04968056D7BB5A34F5E58BFC930CBCACC167D028949802C898853A63E365")))) {
                        if (trim3.contains(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                            Toast.makeText(f69783, trim3.substring(trim3.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))) + 2), 1).show();
                            trim3 = trim3.substring(0, trim3.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))));
                        }
                        f69783.startActivity(new Intent(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672E335C16AE8B38CDE5D74F2B17443C45E"), Uri.parse(!trim3.contains(CryptoBox.decrypt("7F8598621C2C2D6E")) ? trim3.substring(2) : trim3.substring(trim3.lastIndexOf("\">") + 2, trim3.lastIndexOf(CryptoBox.decrypt("4E6B5EB223A4E062"))))));
                        return;
                    } else if (trim3.startsWith(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                        Toast.makeText(f69783, trim3.substring(2), 1).show();
                        return;
                    } else if (trim3.startsWith(CryptoBox.decrypt("499266552C2D2C57")) || trim3.startsWith(CryptoBox.decrypt("8A7A3A1C64D23EF6"))) {
                        m73468(trim3);
                        return;
                    } else {
                        return;
                    }
                case -2:
                    if (trim2.startsWith(m73464(CryptoBox.decrypt("FE0161083793D8CAA1C925533227F7B26E3EC9FBEC5B3848C5132144F4CB5420")))) {
                        Field declaredField3 = dialogInterface.getClass().getSuperclass().getDeclaredField(CryptoBox.decrypt("190567F62F3A2684C9FC4CA8CF90DC11"));
                        declaredField3.setAccessible(true);
                        declaredField3.set(dialogInterface, Boolean.TRUE);
                        return;
                    } else if (trim2.startsWith(m73464(CryptoBox.decrypt("6352198648D6644D8CEE503AC5102735D89C5146153C05C307E94C287C7D7F39")))) {
                        f69783.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } else if (trim2.startsWith(m73464(CryptoBox.decrypt("C749D033AFE42204C50F7DDCD8F0565800DB62E255463F18CD1C0D0504AD5A87")))) {
                        if (trim2.contains(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                            Toast.makeText(f69783, trim2.substring(trim2.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))) + 2), 1).show();
                        }
                        f69780.edit().putString(CryptoBox.decrypt("E187CC0072B98B29C0CB5D87C9BD584F"), C22531.f68355).apply();
                        Field declaredField4 = dialogInterface.getClass().getSuperclass().getDeclaredField(CryptoBox.decrypt("190567F62F3A2684C9FC4CA8CF90DC11"));
                        declaredField4.setAccessible(true);
                        declaredField4.set(dialogInterface, Boolean.TRUE);
                        return;
                    } else if (trim2.startsWith(m73464(CryptoBox.decrypt("EACF04968056D7BB5A34F5E58BFC930CBCACC167D028949802C898853A63E365")))) {
                        if (trim2.contains(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                            Toast.makeText(f69783, trim2.substring(trim2.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))) + 2), 1).show();
                            trim2 = trim2.substring(0, trim2.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))));
                        }
                        f69783.startActivity(new Intent(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672E335C16AE8B38CDE5D74F2B17443C45E"), Uri.parse(!trim2.contains(CryptoBox.decrypt("7F8598621C2C2D6E")) ? trim2.substring(2) : trim2.substring(trim2.lastIndexOf("\">") + 2, trim2.lastIndexOf(CryptoBox.decrypt("4E6B5EB223A4E062"))))));
                        return;
                    } else if (trim2.startsWith(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                        Toast.makeText(f69783, trim2.substring(2), 1).show();
                        return;
                    } else if (trim2.startsWith(CryptoBox.decrypt("499266552C2D2C57")) || trim2.startsWith(CryptoBox.decrypt("8A7A3A1C64D23EF6"))) {
                        m73468(trim2);
                        return;
                    } else {
                        return;
                    }
                case -1:
                    if (trim.startsWith(m73464(CryptoBox.decrypt("FE0161083793D8CAA1C925533227F7B26E3EC9FBEC5B3848C5132144F4CB5420")))) {
                        Field declaredField5 = dialogInterface.getClass().getSuperclass().getDeclaredField(CryptoBox.decrypt("190567F62F3A2684C9FC4CA8CF90DC11"));
                        declaredField5.setAccessible(true);
                        declaredField5.set(dialogInterface, Boolean.TRUE);
                        return;
                    } else if (trim.startsWith(m73464(CryptoBox.decrypt("6352198648D6644D8CEE503AC5102735D89C5146153C05C307E94C287C7D7F39")))) {
                        f69783.finish();
                        Process.killProcess(Process.myPid());
                        System.exit(0);
                        return;
                    } else if (trim.startsWith(m73464(CryptoBox.decrypt("C749D033AFE42204C50F7DDCD8F0565800DB62E255463F18CD1C0D0504AD5A87")))) {
                        if (trim.contains(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                            Toast.makeText(f69783, trim.substring(trim.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))) + 2), 1).show();
                        }
                        f69780.edit().putString(CryptoBox.decrypt("E187CC0072B98B29C0CB5D87C9BD584F"), C22531.f68355).apply();
                        Field declaredField6 = dialogInterface.getClass().getSuperclass().getDeclaredField(CryptoBox.decrypt("190567F62F3A2684C9FC4CA8CF90DC11"));
                        declaredField6.setAccessible(true);
                        declaredField6.set(dialogInterface, Boolean.TRUE);
                        return;
                    } else if (trim.startsWith(m73464(CryptoBox.decrypt("EACF04968056D7BB5A34F5E58BFC930CBCACC167D028949802C898853A63E365")))) {
                        if (trim.contains(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                            Toast.makeText(f69783, trim.substring(trim.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))) + 2), 1).show();
                            trim = trim.substring(0, trim.indexOf(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84"))));
                        }
                        f69783.startActivity(new Intent(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672E335C16AE8B38CDE5D74F2B17443C45E"), Uri.parse(!trim.contains(CryptoBox.decrypt("7F8598621C2C2D6E")) ? trim.substring(2) : trim.substring(trim.lastIndexOf("\">") + 2, trim.lastIndexOf(CryptoBox.decrypt("4E6B5EB223A4E062"))))));
                        return;
                    } else if (trim.startsWith(m73464(CryptoBox.decrypt("2D04BA851107EEB5B6122C84FA5A3C9A640DD6C39A6AB5396291BE0D68192C84")))) {
                        Toast.makeText(f69783, trim.substring(2), 1).show();
                        return;
                    } else if (trim.startsWith(CryptoBox.decrypt("499266552C2D2C57")) || trim.startsWith(CryptoBox.decrypt("8A7A3A1C64D23EF6"))) {
                        m73468(trim);
                        return;
                    } else {
                        return;
                    }
                default:
                    return;
            }
        } catch (Exception e) {
            Toast.makeText(f69783, e.toString(), 1).show();
        }
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(C22531 r7) {
        C22531 r72 = r7;
        super.onPostExecute(r72);
        if (r72 != null && !r72.f68362.equals(CryptoBox.decrypt("056962F65D777234"))) {
            if (!r72.f68372.startsWith(CryptoBox.decrypt("657C78DEFD378479")) || !C22531.f68355.equals(C22531.f68360)) {
                String str = r72.f68369;
                Activity activity = f69783;
                AlertDialog.Builder builder = str.equals(m73464(CryptoBox.decrypt("8537C174988EF331327881D9846F979F254815C9F442B6975121F134A2F6234B"))) ? new AlertDialog.Builder(activity, 5) : str.equals(m73464(CryptoBox.decrypt("34100CCCF071811E438A0CCF270ACC049C3D6C60C566218D888CABA0E60535E4"))) ? new AlertDialog.Builder(activity, 4) : str.equalsIgnoreCase(m73464(CryptoBox.decrypt("CD97BC8BFBBE222C9152D0847AC97AD1349BF691956B6EF84D519773FB915F41"))) ? new AlertDialog.Builder(activity, 3) : str.equalsIgnoreCase(m73464(CryptoBox.decrypt("29D5BA5B6EAC859070CD40734B1CB5701184A91194B9E02F11A8CEDF4A781755"))) ? new AlertDialog.Builder(activity, 2) : str.equals(m73464(CryptoBox.decrypt("D1B996D32EDDC2ADBD9D8B5D841654F28F800C6D9044FAA2AD42F9D11538C2C4"))) ? new AlertDialog.Builder(activity, 1) : new AlertDialog.Builder(activity);
                builder.setTitle(Html.fromHtml(r72.f68363)).setMessage(Html.fromHtml(r72.f68376));
                if (!r72.f68373.equals(CryptoBox.decrypt("056962F65D777234"))) {
                    builder.setPositiveButton(r72.f68370, this);
                }
                if (!r72.f68374.equals(CryptoBox.decrypt("056962F65D777234"))) {
                    builder.setNegativeButton(r72.f68371, this);
                }
                if (!r72.f68361.equals(CryptoBox.decrypt("056962F65D777234"))) {
                    builder.setNeutralButton(r72.f68365, this);
                }
                AlertDialog create = builder.create();
                if (r72.f68375.equals(CryptoBox.decrypt("056962F65D777234"))) {
                    create.setCanceledOnTouchOutside(false);
                }
                if (r72.f68377.equals(CryptoBox.decrypt("657C78DEFD378479"))) {
                    create.getWindow().setDimAmount(0.0f);
                }
                create.show();
                if (r72.f68366.equals(CryptoBox.decrypt("657C78DEFD378479"))) {
                    try {
                        Field declaredField = create.getClass().getSuperclass().getDeclaredField(CryptoBox.decrypt("190567F62F3A2684C9FC4CA8CF90DC11"));
                        declaredField.setAccessible(true);
                        declaredField.set(create, Boolean.FALSE);
                    } catch (Exception e) {
                        publishProgress(e);
                    }
                }
                try {
                    Field declaredField2 = AlertDialog.class.getDeclaredField(CryptoBox.decrypt("B4EF963D62688500"));
                    declaredField2.setAccessible(true);
                    Object obj = declaredField2.get(create);
                    Field declaredField3 = obj.getClass().getDeclaredField(CryptoBox.decrypt("621D4BFD96BC99D8EB0E8459250C6AAC"));
                    declaredField3.setAccessible(true);
                    TextView textView = (TextView) declaredField3.get(obj);
                    if (textView != null) {
                        textView.setTextColor(Color.parseColor(r72.f68379));
                    }
                    Field declaredField4 = obj.getClass().getDeclaredField(CryptoBox.decrypt("D05AB539485845134C453B3FF9E7EAEE"));
                    declaredField4.setAccessible(true);
                    TextView textView2 = (TextView) declaredField4.get(obj);
                    if (textView2 != null) {
                        textView2.setTextColor(Color.parseColor(r72.f68368));
                    }
                } catch (Exception e2) {
                    publishProgress(e2);
                }
                try {
                    create.getButton(-1).setTextColor(Color.parseColor(r72.f68378));
                } catch (Exception e3) {
                    publishProgress(e3);
                }
                try {
                    create.getButton(-2).setTextColor(Color.parseColor(r72.f68367));
                } catch (Exception e4) {
                    publishProgress(e4);
                }
                try {
                    create.getButton(-3).setTextColor(Color.parseColor(r72.f68364));
                } catch (Exception e5) {
                    publishProgress(e5);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onProgressUpdate(Exception[] excArr) {
        Exception[] excArr2 = excArr;
        super.onProgressUpdate(excArr2);
        Exception exc = excArr2[0];
        String stackTraceString = Log.getStackTraceString(exc);
        if (f69781 && excArr2 != null && exc != null && !stackTraceString.isEmpty()) {
            new AlertDialog.Builder(f69783).setTitle(m73464(CryptoBox.decrypt("DECEAF978EDE053345A653D2FEF3E1BAFE8D3B195F89A67DC0C73AA75D446C34"))).setMessage(stackTraceString).setPositiveButton(CryptoBox.decrypt("A35E9295E9852B63"), new DialogInterface$OnClickListenerC22532(this, stackTraceString)).setNegativeButton(CryptoBox.decrypt("EF1C557139AF70BA"), (DialogInterface.OnClickListener) null).create().show();
        }
    }
}
