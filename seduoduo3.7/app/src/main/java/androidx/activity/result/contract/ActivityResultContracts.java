package androidx.activity.result.contract;

import android.annotation.TargetApi;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ActivityResultContracts {

    /* loaded from: classes.dex */
    public static final class RequestMultiplePermissions extends ActivityResultContract<String[], Map<String, Boolean>> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public ActivityResultContract.SynchronousResult<Map<String, Boolean>> mo42724b(@NonNull Context context, @Nullable String[] strArr) {
            if (strArr == null || strArr.length == 0) {
                return new ActivityResultContract.SynchronousResult<>(Collections.emptyMap());
            }
            ArrayMap arrayMap = new ArrayMap();
            boolean z = true;
            for (String str : strArr) {
                boolean z2 = ContextCompat.m40146a(context, str) == 0;
                arrayMap.put(str, Boolean.valueOf(z2));
                if (!z2) {
                    z = false;
                }
            }
            if (z) {
                return new ActivityResultContract.SynchronousResult<>(arrayMap);
            }
            return null;
        }

        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull String[] strArr) {
            return m42736a(strArr);
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Map<String, Boolean> mo38473a(int i, @Nullable Intent intent) {
            if (i != -1) {
                return Collections.emptyMap();
            }
            if (intent == null) {
                return Collections.emptyMap();
            }
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra == null || stringArrayExtra == null) {
                return Collections.emptyMap();
            }
            HashMap hashMap = new HashMap();
            int length = stringArrayExtra.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(stringArrayExtra[i2], Boolean.valueOf(intArrayExtra[i2] == 0));
            }
            return hashMap;
        }

        @NonNull
        /* renamed from: a */
        public static Intent m42736a(@NonNull String[] strArr) {
            return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        }
    }

    /* loaded from: classes.dex */
    public static final class RequestPermission extends ActivityResultContract<String, Boolean> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public ActivityResultContract.SynchronousResult<Boolean> mo42724b(@NonNull Context context, @Nullable String str) {
            if (str == null) {
                return new ActivityResultContract.SynchronousResult<>(false);
            }
            if (ContextCompat.m40146a(context, str) == 0) {
                return new ActivityResultContract.SynchronousResult<>(true);
            }
            return null;
        }

        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull String str) {
            return RequestMultiplePermissions.m42736a(new String[]{str});
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a */
        public Boolean mo38473a(int i, @Nullable Intent intent) {
            int[] intArrayExtra;
            boolean z = false;
            if (intent == null || i != -1 || (intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS")) == null || intArrayExtra.length == 0) {
                return false;
            }
            if (intArrayExtra[0] == 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    @TargetApi(19)
    /* loaded from: classes.dex */
    public static class CreateDocument extends ActivityResultContract<String, Uri> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<Uri> mo42724b(@NonNull Context context, @NonNull String str) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull String str) {
            return new Intent("android.intent.action.CREATE_DOCUMENT").setType("*/*").putExtra("android.intent.extra.TITLE", str);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @Nullable
        /* renamed from: a */
        public final Uri mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return null;
            }
            return intent.getData();
        }
    }

    /* loaded from: classes.dex */
    public static class GetContent extends ActivityResultContract<String, Uri> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<Uri> mo42724b(@NonNull Context context, @NonNull String str) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull String str) {
            return new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @Nullable
        /* renamed from: a */
        public final Uri mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return null;
            }
            return intent.getData();
        }
    }

    @TargetApi(18)
    /* loaded from: classes.dex */
    public static class GetMultipleContents extends ActivityResultContract<String, List<Uri>> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<List<Uri>> mo42724b(@NonNull Context context, @NonNull String str) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull String str) {
            return new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public final List<Uri> mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return Collections.emptyList();
            }
            return m42746a(intent);
        }

        @NonNull
        /* renamed from: a */
        public static List<Uri> m42746a(@NonNull Intent intent) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (intent.getData() != null) {
                linkedHashSet.add(intent.getData());
            }
            ClipData clipData = intent.getClipData();
            if (clipData == null && linkedHashSet.isEmpty()) {
                return Collections.emptyList();
            }
            if (clipData != null) {
                for (int i = 0; i < clipData.getItemCount(); i++) {
                    Uri uri = clipData.getItemAt(i).getUri();
                    if (uri != null) {
                        linkedHashSet.add(uri);
                    }
                }
            }
            return new ArrayList(linkedHashSet);
        }
    }

    @TargetApi(19)
    /* loaded from: classes.dex */
    public static class OpenDocument extends ActivityResultContract<String[], Uri> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<Uri> mo42724b(@NonNull Context context, @NonNull String[] strArr) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull String[] strArr) {
            return new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @Nullable
        /* renamed from: a */
        public final Uri mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return null;
            }
            return intent.getData();
        }
    }

    @TargetApi(21)
    /* loaded from: classes.dex */
    public static class OpenDocumentTree extends ActivityResultContract<Uri, Uri> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<Uri> mo42724b(@NonNull Context context, @Nullable Uri uri) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @Nullable Uri uri) {
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            if (Build.VERSION.SDK_INT >= 26 && uri != null) {
                intent.putExtra("android.provider.extra.INITIAL_URI", uri);
            }
            return intent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @Nullable
        /* renamed from: a */
        public final Uri mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return null;
            }
            return intent.getData();
        }
    }

    @TargetApi(19)
    /* loaded from: classes.dex */
    public static class OpenMultipleDocuments extends ActivityResultContract<String[], List<Uri>> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<List<Uri>> mo42724b(@NonNull Context context, @NonNull String[] strArr) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull String[] strArr) {
            return new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public final List<Uri> mo38473a(int i, @Nullable Intent intent) {
            if (i != -1 || intent == null) {
                return Collections.emptyList();
            }
            return GetMultipleContents.m42746a(intent);
        }
    }

    /* loaded from: classes.dex */
    public static final class PickContact extends ActivityResultContract<Void, Uri> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @Nullable Void r2) {
            return new Intent("android.intent.action.PICK").setType("vnd.android.cursor.dir/contact");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @Nullable
        /* renamed from: a */
        public Uri mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return null;
            }
            return intent.getData();
        }
    }

    /* loaded from: classes.dex */
    public static final class StartActivityForResult extends ActivityResultContract<Intent, ActivityResult> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull Intent intent) {
            return intent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a */
        public ActivityResult mo38473a(int i, @Nullable Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    /* loaded from: classes.dex */
    public static final class StartIntentSenderForResult extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull IntentSenderRequest intentSenderRequest) {
            return new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a */
        public ActivityResult mo38473a(int i, @Nullable Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    /* loaded from: classes.dex */
    public static class TakePicture extends ActivityResultContract<Uri, Boolean> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<Boolean> mo42724b(@NonNull Context context, @NonNull Uri uri) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull Uri uri) {
            return new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a */
        public final Boolean mo38473a(int i, @Nullable Intent intent) {
            return Boolean.valueOf(i == -1);
        }
    }

    /* loaded from: classes.dex */
    public static class TakePicturePreview extends ActivityResultContract<Void, Bitmap> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<Bitmap> mo42724b(@NonNull Context context, @Nullable Void r2) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @Nullable Void r2) {
            return new Intent("android.media.action.IMAGE_CAPTURE");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @Nullable
        /* renamed from: a */
        public final Bitmap mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return null;
            }
            return (Bitmap) intent.getParcelableExtra("data");
        }
    }

    /* loaded from: classes.dex */
    public static class TakeVideo extends ActivityResultContract<Uri, Bitmap> {
        @Nullable
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public final ActivityResultContract.SynchronousResult<Bitmap> mo42724b(@NonNull Context context, @NonNull Uri uri) {
            return null;
        }

        @NonNull
        @CallSuper
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, @NonNull Uri uri) {
            return new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", uri);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @Nullable
        /* renamed from: a */
        public final Bitmap mo38473a(int i, @Nullable Intent intent) {
            if (intent == null || i != -1) {
                return null;
            }
            return (Bitmap) intent.getParcelableExtra("data");
        }
    }
}
