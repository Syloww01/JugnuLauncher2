package com.kdt.mcgui;

import android.content.*;
import android.util.*;
import android.graphics.*;
import android.widget.EditText;

public class MineEditText extends androidx.appcompat.widget.AppCompatEditText {
	public MineEditText(Context ctx) {
		super(ctx);
		init();
	}

	public MineEditText(Context ctx, AttributeSet attrs) {
		super(ctx, attrs);
		init();
	}

	public void init() {
		setBackgroundColor(Color.parseColor("#F4F7F5"));
		setTextColor(Color.parseColor("#10241A"));
		setHintTextColor(Color.parseColor("#3B5C4A"));
		setPadding(8, 8, 8, 8);
	}
}
