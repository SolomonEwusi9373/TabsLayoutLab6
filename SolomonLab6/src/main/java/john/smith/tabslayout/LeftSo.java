package john.smith.tabslayout;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import java.util.Objects;

/**
 * Name: Solomon Ewusi
 * Student ID: N01659373

 * This fragment represents the first tab (LeftSo) in the tab layout.
 * It allows user interaction and passes data to the second fragment (RightSi).
 */

public class LeftSo extends Fragment {

    private RadioGroup solRadioGroupColors;

    public LeftSo() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize UI elements
        solRadioGroupColors = view.findViewById(R.id.solRadioGroupColors);
        Button solButtonSubmit = view.findViewById(R.id.solButtonSubmit);

        solButtonSubmit.setOnClickListener(v -> {
            // Get selected radio button
            int selectedId = solRadioGroupColors.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(getActivity(), "Please select a color", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadioButton = view.findViewById(selectedId);
            String selectedColor = selectedRadioButton.getText().toString().trim();

            // Show Toast message
            Toast.makeText(getActivity(), "Selected Color: " + selectedColor, Toast.LENGTH_LONG).show();

            // ✅ Send selected color to RightSi using Fragment Result API
            Bundle bundle = new Bundle();
            bundle.putString("selectedColor", selectedColor);
            getParentFragmentManager().setFragmentResult("colorKey", bundle);

            // ✅ Switch to Tab 2
            ViewPager2 viewPager = requireActivity().findViewById(R.id.solViewPager);
            viewPager.setCurrentItem(1, true); // Move to RightSi (Tab 2) smoothly
        });
    }
}
