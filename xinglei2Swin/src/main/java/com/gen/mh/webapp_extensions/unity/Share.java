package com.gen.mh.webapp_extensions.unity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.gen.mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.mh.webapps.unity.Function;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.iceteck.silicompressorr.FileUtils;
import com.seven.movie.common.utils.IOUtils;
import com.yanzhenjie.permission.Permission;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;

public class Share extends Function {
    public Share() {
        registerMethod("invoke", new -$$Lambda$0zyiYwmT3R7OF6iHoh19VgfGyZY());
    }

    public void invoke(MethodCallback methodCallback, Object... objArr) {
        getWebViewFragment().getActivity().runOnUiThread(new Share$1(this, objArr, methodCallback));
    }

    public void initData(MethodCallback methodCallback, Object... objArr) {
        List list = (List) objArr[0];
        shareText(getImageStringText(list), getTextString(list));
        methodCallback.run(Boolean.valueOf(1));
    }

    public void shareText(String str, String str2) {
        str = getImageString(str);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType(FileUtils.MIME_TYPE_TEXT);
        intent.putExtra("android.intent.extra.TEXT", str2);
        if (getBitmap(str) != null) {
            str = saveBitmap(getBitmap(str));
            if (str != null) {
                intent.putExtra("android.intent.extra.STREAM", str);
                intent.setType(FileUtils.MIME_TYPE_IMAGE);
            }
        }
        getWebViewFragment().getContext().startActivity(Intent.createChooser(intent, "分享到"));
    }

    public String getImageString(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.split(",");
            if (str.length >= 2) {
                return str[1];
            }
        }
        return "";
    }

    public Bitmap getBitmap(String str) {
        str = Base64.decode(str, 0);
        return BitmapFactory.decodeByteArray(str, 0, str.length);
    }

    private Uri saveBitmap(Bitmap bitmap) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Environment.getExternalStorageDirectory());
            stringBuilder.append("/web_app/share_pic.jpg");
            File file = new File(stringBuilder.toString());
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
            OutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(CompressFormat.PNG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return getNewUri(file);
        } catch (Bitmap bitmap2) {
            bitmap2.printStackTrace();
            return null;
        } catch (Bitmap bitmap22) {
            bitmap22.printStackTrace();
            return null;
        }
    }

    public Uri getNewUri(File file) {
        if (VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        if (!file.exists()) {
            return null;
        }
        Context context = getWebViewFragment().getContext();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getWebViewFragment().getContext().getPackageName());
        stringBuilder.append(".websdk.fileprovider");
        return FileProvider.getUriForFile(context, stringBuilder.toString(), file);
    }

    public String getTextString(List list) {
        String str = "";
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                CharSequence charSequence = "data:image";
                if (((String) list.get(i)).contains(charSequence)) {
                    ((String) list.get(i)).contains(charSequence);
                } else if (TextUtils.isEmpty(str)) {
                    str = (String) list.get(i);
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
                    stringBuilder.append((String) list.get(i));
                    str = stringBuilder.toString();
                }
            }
        }
        return str;
    }

    public String getImageStringText(List list) {
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                if (((String) list.get(i)).contains("data:image")) {
                    return (String) list.get(i);
                }
            }
        }
        return "";
    }

    private void requestPermissionsHere(final MethodCallback methodCallback, final Object... objArr) {
        new RxPermissions(getWebViewFragment().getActivity()).request(new String[]{Permission.WRITE_EXTERNAL_STORAGE, Permission.READ_EXTERNAL_STORAGE}).subscribe(new Consumer<Boolean>() {
            public void accept(Boolean bool) throws Exception {
                if (bool.booleanValue() != null) {
                    Share.this.initData(methodCallback, objArr);
                } else {
                    Toast.makeText(Share.this.getWebViewFragment().getContext(), "未授权权限，该功能不能使用", 0).show();
                }
            }
        });
    }
}
