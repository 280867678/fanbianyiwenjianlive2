package org.fourthline.cling.support.shared.log;

import org.seamless.swing.logging.LogMessage;

public interface LogView$Presenter {
    void init();

    void onExpand(LogMessage logMessage);

    void pushMessage(LogMessage logMessage);
}
