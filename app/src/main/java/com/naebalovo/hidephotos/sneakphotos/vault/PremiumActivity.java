package com.naebalovo.hidephotos.sneakphotos.vault;

import android.animation.*;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.media.MediaPlayer;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Vibrator;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class PremiumActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	
	private ScrollView vscroll1;
	private LinearLayout linear1;
	private ScrollView vscroll2;
	private LinearLayout linear3;
	private TextView textview1;
	private TextView textview2;
	private ImageView imageview1;
	private TextView premium;
	private TextView textview7;
	private TextView textview8;
	
	private MediaPlayer media_player;
	private TimerTask timer;
	private ObjectAnimator obj_anim = new ObjectAnimator();
	private Vibrator vibrator;
	private ObjectAnimator prem_anim = new ObjectAnimator();
	private ObjectAnimator prem_anim_bounce = new ObjectAnimator();
	private ObjectAnimator prem_anim_move = new ObjectAnimator();
	private Intent intent = new Intent();
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.premium);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		vscroll1 = findViewById(R.id.vscroll1);
		linear1 = findViewById(R.id.linear1);
		vscroll2 = findViewById(R.id.vscroll2);
		linear3 = findViewById(R.id.linear3);
		textview1 = findViewById(R.id.textview1);
		textview2 = findViewById(R.id.textview2);
		imageview1 = findViewById(R.id.imageview1);
		premium = findViewById(R.id.premium);
		textview7 = findViewById(R.id.textview7);
		textview8 = findViewById(R.id.textview8);
		vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
		dialog = new AlertDialog.Builder(this);
		
		premium.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				dialog.setTitle("Подтверждение покупки");
				dialog.setMessage("Сервис \"HideR\" запрашивает оплату:\n\n199990 ₽\n\nОплатить?");
				dialog.setPositiveButton("Оплатить", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						SketchwareUtil.showMessage(getApplicationContext(), "Успешная оплата.");
						intent.setClass(getApplicationContext(), ScamActivity.class);
						startActivity(intent);
						media_player.setLooping(false);
						media_player.release();
					}
				});
				dialog.setNegativeButton("Отмена", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				dialog.create().show();
			}
		});
		
		textview7.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				media_player.reset();
				media_player.setLooping(false);
				media_player = MediaPlayer.create(getApplicationContext(), R.raw.deactivate);
				media_player.start();
				finish();
			}
		});
		
		prem_anim_move.addListener(new Animator.AnimatorListener() {
			@Override
			public void onAnimationStart(Animator _param1) {
				
			}
			
			@Override
			public void onAnimationEnd(Animator _param1) {
				premium.setTranslationX((float)(0));
			}
			
			@Override
			public void onAnimationCancel(Animator _param1) {
				
			}
			
			@Override
			public void onAnimationRepeat(Animator _param1) {
				
			}
		});
	}
	
	private void initializeLogic() {
		textview7.setVisibility(View.GONE);
		final View decorView = getWindow().getDecorView();
		decorView.setSystemUiVisibility(
		    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
		
		    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
		    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
		
		    | View.SYSTEM_UI_FLAG_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
		media_player = MediaPlayer.create(getApplicationContext(), R.raw.activate);
		media_player.start();
		timer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						media_player = MediaPlayer.create(getApplicationContext(), R.raw.ambient);
						media_player.setLooping(true);
						media_player.start();
					}
				});
			}
		};
		_timer.schedule(timer, (int)(1600));
		obj_anim.setTarget(textview1);
		obj_anim.setPropertyName("translationY");
		obj_anim.setFloatValues((float)(-50));
		obj_anim.setRepeatCount((int)(600000));
		obj_anim.setDuration((int)(2000));
		obj_anim.setRepeatMode(ValueAnimator.REVERSE);
		obj_anim.setInterpolator(new LinearInterpolator());
		prem_anim.setTarget(premium);
		prem_anim.setPropertyName("scaleX");
		prem_anim.setInterpolator(new LinearInterpolator());
		prem_anim.setFloatValues((float)(1.4d));
		prem_anim.setDuration((int)(2000));
		prem_anim.setRepeatCount((int)(600000));
		prem_anim.setRepeatMode(ValueAnimator.REVERSE);
		prem_anim_bounce.setTarget(premium);
		prem_anim_bounce.setPropertyName("scaleY");
		prem_anim_bounce.setInterpolator(new LinearInterpolator());
		prem_anim_bounce.setFloatValues((float)(1.4d));
		prem_anim_bounce.setDuration((int)(2000));
		prem_anim_bounce.setRepeatCount((int)(600000));
		prem_anim_bounce.setRepeatMode(ValueAnimator.REVERSE);
		obj_anim.start();
		prem_anim.start();
		prem_anim_bounce.start();
		timer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						textview7.setVisibility(View.VISIBLE);
					}
				});
			}
		};
		_timer.schedule(timer, (int)(3500));
	}
	
	@Override
	public void onBackPressed() {
		vibrator.vibrate((long)(2000));
		prem_anim_move.setTarget(premium);
		prem_anim_move.setPropertyName("translationX");
		prem_anim_move.setInterpolator(new LinearInterpolator());
		prem_anim_move.setFloatValues((float)(-100), (float)(100));
		prem_anim_move.setDuration((int)(100));
		prem_anim_move.setRepeatCount((int)(10));
		prem_anim_move.setRepeatMode(ValueAnimator.REVERSE);
		prem_anim_move.start();
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}