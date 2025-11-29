package cn.tillusory.tiui.custom;

import android.content.Context;
import cn.tillusory.sdk.TiSDK;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TiFileUtil {
    public static void resetFile(final Context context) {
        new Thread(new Runnable() { // from class: cn.tillusory.tiui.custom.TiFileUtil.1
            @Override // java.lang.Runnable
            public void run() {
                String modifyJsonByExistsFile = TiFileUtil.modifyJsonByExistsFile(context, TiFileUtil.getJsonString(context, "sticker/stickers.json"), "stickers");
                TiFileUtil.modifyFile(modifyJsonByExistsFile, TiSDK.getStickerPath(context) + File.separator + "stickers.json");
                String modifyJsonByExistsFile2 = TiFileUtil.modifyJsonByExistsFile(context, TiFileUtil.getJsonString(context, "interaction/interactions.json"), "interactions");
                TiFileUtil.modifyFile(modifyJsonByExistsFile2, TiSDK.getInteractionPath(context) + File.separator + "interactions.json");
                String modifyJsonByExistsFile3 = TiFileUtil.modifyJsonByExistsFile(context, TiFileUtil.getJsonString(context, "mask/masks.json"), "masks");
                TiFileUtil.modifyFile(modifyJsonByExistsFile3, TiSDK.getMaskPath(context) + File.separator + "masks.json");
                String modifyJsonByExistsFile4 = TiFileUtil.modifyJsonByExistsFile(context, TiFileUtil.getJsonString(context, "gift/gifts.json"), "gifts");
                TiFileUtil.modifyFile(modifyJsonByExistsFile4, TiSDK.getGiftPath(context) + File.separator + "gifts.json");
                String jsonString = TiFileUtil.getJsonString(context, "watermark/watermarks.json");
                TiFileUtil.modifyFile(jsonString, TiSDK.getWatermarkPath(context) + File.separator + "watermarks.json");
                String jsonString2 = TiFileUtil.getJsonString(context, "greenscreen/greenscreens.json");
                TiFileUtil.modifyFile(jsonString2, TiSDK.getGreenScreenPath(context) + File.separator + "greenscreens.json");
                String modifyJsonByExistsFile5 = TiFileUtil.modifyJsonByExistsFile(context, TiFileUtil.getJsonString(context, "portrait/portraits.json"), "portraits");
                TiFileUtil.modifyFile(modifyJsonByExistsFile5, TiSDK.getPortraitPath(context) + File.separator + "portraits.json");
                String modifyJsonByExistsFile6 = TiFileUtil.modifyJsonByExistsFile(context, TiFileUtil.getJsonString(context, "makeup/makeups.json"), "makeups");
                TiFileUtil.modifyFile(modifyJsonByExistsFile6, TiSDK.getMakeupPath(context) + File.separator + "makeups.json");
            }
        }).start();
    }

    public static String modifyJsonByExistsFile(Context context, String str, String str2) {
        JsonArray asJsonArray = ((JsonObject) new Gson().fromJson(str, (Class<Object>) JsonObject.class)).getAsJsonArray(str2);
        Iterator<JsonElement> it2 = asJsonArray.iterator();
        while (it2.hasNext()) {
            JsonObject asJsonObject = it2.next().getAsJsonObject();
            String str3 = "";
            String str4 = "";
            if (asJsonObject.has("name")) {
                str3 = asJsonObject.get("name").getAsString();
            }
            if (asJsonObject.has("type")) {
                str4 = asJsonObject.get("type").getAsString();
            }
            if (isFileExists(getResourcePath(context, str2, str3, str4))) {
                asJsonObject.addProperty("downloaded", (Boolean) true);
            }
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(str2, asJsonArray);
        return jsonObject.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static String getResourcePath(Context context, String str, String str2, String str3) {
        char c;
        switch (str.hashCode()) {
            case 98352451:
                if (str.equals("gifts")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 103667463:
                if (str.equals("masks")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 832622730:
                if (str.equals("makeups")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1132443704:
                if (str.equals("portraits")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1332671649:
                if (str.equals("interactions")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1531715286:
                if (str.equals("stickers")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return TiSDK.getStickerPath(context) + File.separator + str2;
            case 1:
                return TiSDK.getInteractionPath(context) + File.separator + str2;
            case 2:
                return TiSDK.getMaskPath(context) + File.separator + str2;
            case 3:
                return TiSDK.getGiftPath(context) + File.separator + str2;
            case 4:
                return TiSDK.getPortraitPath(context) + File.separator + str2;
            case 5:
                return TiSDK.getMakeupPath(context) + File.separator + str3 + File.separator + str2;
            default:
                return "";
        }
    }

    private static boolean isFileExists(String str) {
        return new File(str).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getJsonString(Context context, String str) {
        IOException e;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                        } catch (IOException e2) {
                            e = e2;
                            bufferedReader = bufferedReader2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            } catch (IOException e5) {
                e = e5;
            }
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void modifyFile(String str, String str2) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(str2, false));
            bufferedWriter.append((CharSequence) str);
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void copyAssetsFiles(Context context, String str, String str2) {
        String str3;
        try {
            String[] list = context.getAssets().list(str);
            if (list.length > 0) {
                for (String str4 : list) {
                    if (str != null && !"".equals(str) && !"/".equals(str)) {
                        str3 = str.endsWith("/") ? str + str4 : str + "/" + str4;
                        copyAssetsFiles(context, str3, str2 + "/" + str4);
                    }
                    str3 = str4;
                    copyAssetsFiles(context, str3, str2 + "/" + str4);
                }
                return;
            }
            new File(str2).getParentFile().mkdirs();
            InputStream open = context.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    open.close();
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
