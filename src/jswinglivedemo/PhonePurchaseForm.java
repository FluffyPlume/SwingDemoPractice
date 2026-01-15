package jswinglivedemo;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ItemEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class PhonePurchaseForm extends JPanel {
	
	private double basePrice;
	private double storagePrice;
	private double shippingFee;
	private double addon1;
	private double addon2;
	private double discountRate = 1;
	private JLabel priceHeader;
		
	public PhonePurchaseForm() {
		super();
		
		setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
		setBorder(
			BorderFactory.createEmptyBorder(20, 20, 20, 20)
		);
		
		initialize();
	}
	
	
	private void initialize() {
		var selectionPanel = new JPanel();
		selectionPanel.setLayout(new BoxLayout(selectionPanel, BoxLayout.Y_AXIS));
		
		selectionPanel.setBorder(
				BorderFactory.createCompoundBorder(
					BorderFactory.createLineBorder(Color.BLACK, 4),
					BorderFactory.createEmptyBorder(20, 20, 20, 20)	
				)
		);
		
	
		var buyIphoneHeader = new JLabel("Buy Iphone 17 Pro");
		var headerFont = buyIphoneHeader.getFont();
		Font derivedFont = headerFont.deriveFont(Font.BOLD, 32f);
		buyIphoneHeader.setFont(derivedFont);
		selectionPanel.add(buyIphoneHeader);
		
		var priceStartsAtLabel = new JLabel("From 79,990.00");
		selectionPanel.add(priceStartsAtLabel);
		
		var iphoneProRadioButton = new JRadioButton("Iphone 17 Pro (6.3-Inch display, from 79,990)");
		var iphoneProMaxRadioButton = new JRadioButton("Iphone 17 Pro Max(6.8-Inch display, from 86,990)");
		
		var modelVariantPanel = createVariantPanel(
				"Model which is best for you?", 
				List.of(iphoneProRadioButton, iphoneProMaxRadioButton)
		);
		
		selectionPanel.add(Box.createVerticalStrut(10));
		selectionPanel.add(modelVariantPanel);
		
		
		String[] colorOptions = new String[] {"Color - White", "Color - Black", "Color - Purple"};
		JComboBox<String> finishComboBox = new JComboBox<>(colorOptions);
		
		var colorVariantPanel = createVariantPanel(
			"Finish. Pick your favourite",
			List.of(finishComboBox)
		);
		
		selectionPanel.add(Box.createVerticalStrut(10));
		selectionPanel.add(colorVariantPanel);
		
		var storage256GButton = new JRadioButton("256GB");
		var storage512GButton = new JRadioButton("512GB");
		var storage1TButton = new JRadioButton("1TB");
		var storage2TButton = new JRadioButton("2TB (Pro Max only)");
		
		var storageVariantPanel = createVariantPanel(
				"Storage. Which one are you gonna choose?",
				List.of(storage256GButton, storage512GButton, storage1TButton, storage2TButton)
		);
		
		selectionPanel.add(Box.createVerticalStrut(10));
		selectionPanel.add(storageVariantPanel);
		
		var orderSummaryPanel = new JPanel();
		orderSummaryPanel.setLayout(new BoxLayout(orderSummaryPanel, BoxLayout.Y_AXIS));
		orderSummaryPanel.setBorder(
				BorderFactory.createCompoundBorder(
					BorderFactory.createLineBorder(Color.BLACK, 4),
					BorderFactory.createEmptyBorder(20, 20, 20, 20)	
				)
		);
		
		var orderSummaryHeader = new JLabel("Order Summary");
		orderSummaryHeader.setFont(derivedFont);
		orderSummaryPanel.add(orderSummaryHeader);
		
		var contactInformationLabel = new JLabel("Contact Information");
		var header2Font = contactInformationLabel.getFont();
		Font derived2Font = header2Font.deriveFont(Font.BOLD, 16f);
		contactInformationLabel.setFont(derived2Font);
		orderSummaryPanel.add(contactInformationLabel);
		
		var contactFormPanel = createFormPanel();
		orderSummaryPanel.add(contactFormPanel);
		
		var deliveryLabel = new JLabel("Delivery");
		deliveryLabel.setFont(derived2Font);
		orderSummaryPanel.add(deliveryLabel);
		
		var shipButton = new JRadioButton("Ship(+500)");
		var pickupButton = new JRadioButton("Pick up(Free)");
		
		var deliveryPanel = createOptionPanel(
				List.of(shipButton, pickupButton)
		);
		orderSummaryPanel.add(deliveryPanel);
		
		var addonLabel = new JLabel("Add-ons");
		addonLabel.setFont(derived2Font);
		orderSummaryPanel.add(addonLabel);
		
		var appleCareCheckBox = new JCheckBox("1-year AppleCare+ (+14,000)");
		var iCloudCheckBox = new JCheckBox("1-month iCloud 200GB (+179)");
		var addonPanel = createCheckboxPanel(
			List.of(appleCareCheckBox, iCloudCheckBox)	
		);
		orderSummaryPanel.add(addonPanel);
		
		var discountLabel = new JLabel("Discount");
		discountLabel.setFont(derived2Font);
		orderSummaryPanel.add(discountLabel);
		
		var sellSoulCheckBox = new JCheckBox("Sell your soul to apple (-1%)");
		var discountPanel = createCheckboxPanel(
			List.of(sellSoulCheckBox)	
		);
		orderSummaryPanel.add(discountPanel);
		
		
		priceHeader = new JLabel("Total Price: " + basePrice);
		priceHeader.setFont(derivedFont);
			
		orderSummaryPanel.add(priceHeader);
		
		var continueToPayment = new JButton("Continue To Payment");
		orderSummaryPanel.add(continueToPayment);
		
		iphoneProRadioButton.addItemListener(e -> {
			this.basePrice = 79_990.00; 
		    storage2TButton.setEnabled(false); 
		    if (storage2TButton.isSelected()) {
		        storage256GButton.setSelected(true); 
		        this.storagePrice = 0.00;     
		    }
			updateTotalPrice();
		});
		iphoneProMaxRadioButton.addItemListener(e -> {
			this.basePrice = 86_990.00; 
			storage2TButton.setEnabled(true); 
			updateTotalPrice();
		});	
		storage256GButton.addItemListener(e -> {
			this.storagePrice = 0.00;
			updateTotalPrice();
		});
		storage512GButton.addItemListener(e -> {
			this.storagePrice = 1_000.00;
			updateTotalPrice();
		});
		storage1TButton.addItemListener(e -> {
			this.storagePrice = 2_000.00;
			updateTotalPrice();
		});
		storage2TButton.addItemListener(e -> {
			this.storagePrice = 3_000.00;
			updateTotalPrice();
		});
		shipButton.addItemListener(e -> {
			if(e.getStateChange() == ItemEvent.SELECTED) {
				this.shippingFee += 500.00;
			} else {
				this.shippingFee -= 500.00;
			}
			updateTotalPrice();
		});
		pickupButton.addItemListener(e -> {
			this.shippingFee = 0.00;
			updateTotalPrice();
		});
		appleCareCheckBox.addItemListener(e -> {
			if(e.getStateChange() == ItemEvent.SELECTED) {
				this.addon1 += 14_000.00;
			} else {
				this.addon1 -= 14_000.00;
			}
			updateTotalPrice();
		});
		iCloudCheckBox.addItemListener(e -> {
			if(e.getStateChange() == ItemEvent.SELECTED) {
				this.addon2 += 179;
			} else {
				this.addon2 -= 179;
			}
			updateTotalPrice();
		});
		sellSoulCheckBox.addItemListener(e -> {
			if(e.getStateChange() == ItemEvent.SELECTED) {
				this.discountRate = 0.1;
			} else {
				this.discountRate = 1;
			}
			updateTotalPrice();
		});
		
		this.add(selectionPanel);
		this.add(Box.createHorizontalStrut(10));
		this.add(orderSummaryPanel);
	}
	

	private JPanel createVariantPanel(String title, List<JComponent> components) {
		return createVariantPanel(title, components, new GridLayout(0, 1, 0, 10));
	}
	
	private JPanel createVariantPanel(String title, List<JComponent> components, java.awt.LayoutManager layout) {
		var panel = new JPanel();
    
		panel.setLayout(layout);
    
		panel.setAlignmentX(LEFT_ALIGNMENT);
		panel.setBorder(
				BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(title),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
				)
		);
    
		var buttonGroup = new ButtonGroup();
		for (var component : components) {
			if(component instanceof JRadioButton jRadioButton) buttonGroup.add(jRadioButton);
			panel.add(component);   
		}
		return panel;
	}
	
	private JPanel createFormPanel() {
	    var panel = new JPanel();
	    panel.setLayout(new java.awt.GridBagLayout());
	    panel.setAlignmentX(LEFT_ALIGNMENT);
	    
	    panel.setBorder(
	        BorderFactory.createCompoundBorder(
	            BorderFactory.createLineBorder(Color.black, 1),
	            BorderFactory.createEmptyBorder(20, 20, 20, 20)
	        )
	    );

	    var gbc = new java.awt.GridBagConstraints();
	    gbc.insets = new java.awt.Insets(5, 5, 5, 5); 
	    gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
	    gbc.weightx = 1.0; 
	    
	    gbc.gridx = 0; gbc.gridy = 0; 
	    panel.add(new JLabel("First name"), gbc);

	    gbc.gridx = 1; gbc.gridy = 0;
	    panel.add(new JLabel("Last name"), gbc);

	    gbc.gridx = 0; gbc.gridy = 1;
	    panel.add(new JTextField(10), gbc);

	    gbc.gridx = 1; gbc.gridy = 1;
	    panel.add(new JTextField(10), gbc);
	    
	    gbc.gridx = 0; gbc.gridy = 2;
	    gbc.gridwidth = 1; 
	    panel.add(new JLabel("Email"), gbc);

	    gbc.gridx = 0; gbc.gridy = 3;
	    gbc.gridwidth = 1; 
	    panel.add(new JTextField(20), gbc);

	    return panel;
	}
	
	private JPanel createOptionPanel(List<JComponent> components) {
		var panel = new JPanel();
		panel.setLayout(new FlowLayout());
		panel.setLayout(new FlowLayout(FlowLayout.LEFT));
		panel.setAlignmentX(LEFT_ALIGNMENT);

		var buttonGroup = new ButtonGroup();
		for (var component : components) {
			if(component instanceof JRadioButton jRadioButton) buttonGroup.add(jRadioButton);
			panel.add(component);   
		}
		
		return panel;
	}
	
	private JPanel createCheckboxPanel(List<JComponent> components) {
		var panel = new JPanel();
		panel.setLayout(new FlowLayout());
		panel.setLayout(new FlowLayout(FlowLayout.LEFT));
		panel.setAlignmentX(LEFT_ALIGNMENT);
		for (var component : components) {
			panel.add(component);   
		}
		
		return panel;
	}
	
	private void updateTotalPrice() {
		double addonTotal = addon1 + addon2;
		double total = basePrice + storagePrice + shippingFee + addonTotal;
		double discountTotal = total * discountRate;
		if (discountTotal == total) {
			priceHeader.setText("Total Price: " + total);
		} else {
			double finalTotal = total - discountTotal;
			priceHeader.setText("Total Price: " + finalTotal);
		}
	}
	
}
