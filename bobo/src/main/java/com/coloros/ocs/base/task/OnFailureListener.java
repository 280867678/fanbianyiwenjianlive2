package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;

public interface OnFailureListener {
    void onFailure(@NonNull Exception exc);
}
