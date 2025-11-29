package com.yanzhenjie.permission.runtime;

import androidx.annotation.NonNull;
import com.yanzhenjie.permission.checker.PermissionChecker;
import com.yanzhenjie.permission.checker.StrictChecker;
import com.yanzhenjie.permission.source.Source;
import com.yanzhenjie.permission.task.TaskExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes10.dex */
public class LRequest extends BaseRequest {
    private static final PermissionChecker STRICT_CHECKER = new StrictChecker();
    private List<String> mPermissions;
    private Source mSource;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LRequest(Source source) {
        super(source);
        this.mSource = source;
    }

    @Override // com.yanzhenjie.permission.runtime.PermissionRequest
    public PermissionRequest permission(@NonNull String... strArr) {
        this.mPermissions = new ArrayList();
        this.mPermissions.addAll(Arrays.asList(strArr));
        return this;
    }

    @Override // com.yanzhenjie.permission.runtime.PermissionRequest
    public PermissionRequest permission(@NonNull String[]... strArr) {
        this.mPermissions = new ArrayList();
        for (String[] strArr2 : strArr) {
            this.mPermissions.addAll(Arrays.asList(strArr2));
        }
        return this;
    }

    @Override // com.yanzhenjie.permission.runtime.PermissionRequest
    public void start() {
        this.mPermissions = BaseRequest.filterPermissions(this.mPermissions);
        new TaskExecutor<List<String>>(this.mSource.getContext()) { // from class: com.yanzhenjie.permission.runtime.LRequest.1
            /* JADX INFO: Access modifiers changed from: protected */
            public List<String> doInBackground(Void... voidArr) {
                return BaseRequest.getDeniedPermissions(LRequest.STRICT_CHECKER, LRequest.this.mSource, LRequest.this.mPermissions);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void onFinish(List<String> list) {
                if (list.isEmpty()) {
                    LRequest lRequest = LRequest.this;
                    lRequest.callbackSucceed(lRequest.mPermissions);
                    return;
                }
                LRequest.this.callbackFailed(list);
            }
        }.execute();
    }
}
