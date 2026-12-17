package com.reecedunn.espeak.preference;

import android.app.AlertDialog;
import android.content.Context;
import android.preference.DialogPreference;
import android.util.AttributeSet;

@SuppressWarnings("deprecation")
public class InfoDialogPreference extends DialogPreference {
    public InfoDialogPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public InfoDialogPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        super.onPrepareDialogBuilder(builder);
        builder.setNegativeButton(null, null);
    }
}
